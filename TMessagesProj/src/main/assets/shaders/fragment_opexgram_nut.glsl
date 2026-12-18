precision highp float;

uniform sampler2D u_Texture;
uniform sampler2D u_PantsTexture;
uniform mat4 world;
uniform bool night;
uniform float time;
uniform float u_pants;
uniform float u_glitter;
uniform vec4 u_slap;

varying vec3 vNormal;
varying vec2 vUV;
varying vec3 vLocal;

const vec4 PANTS_BOX = vec4(-20.0, 20.0, -29.0, -1.0);
const vec2 CHEEK_L = vec2(-6.8, -14.5);
const vec2 CHEEK_R = vec2(6.8, -14.5);
const vec3 SLAP_COLOR = vec3(0.93, 0.27, 0.25);

float capsule(vec2 p, vec2 a, vec2 b, float r) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / dot(ba, ba), 0.0, 1.0);
    return length(pa - ba * h) - r;
}

float hand(vec2 p) {
    p /= 0.85;
    float d = (length((p - vec2(0.0, -1.2)) / vec2(2.7, 2.5)) - 1.0) * 2.5;
    d = min(d, capsule(p, vec2(-2.0, 0.6), vec2(-2.5, 4.3), 0.62));
    d = min(d, capsule(p, vec2(-0.7, 1.0), vec2(-0.8, 5.4), 0.66));
    d = min(d, capsule(p, vec2(0.7, 1.0), vec2(0.8, 5.2), 0.66));
    d = min(d, capsule(p, vec2(1.9, 0.6), vec2(2.3, 4.0), 0.58));
    d = min(d, capsule(p, vec2(2.4, -1.8), vec2(4.6, 0.4), 0.7));
    return 1.0 - smoothstep(-0.25, 0.35, d);
}

float slapMark(vec2 p, vec2 c, float k, float a) {
    if (k <= 0.0) {
        return 0.0;
    }
    vec2 d = p - c;
    float cs = cos(a);
    float sn = sin(a);
    vec2 r = vec2(cs * d.x - sn * d.y, sn * d.x + cs * d.y);
    float glow = max(0.0, 1.0 - dot(d, d) / 72.0);
    return k * max(hand(r) * 0.8, glow * 0.35);
}

void main() {
    vec3 base = texture2D(u_Texture, vUV).rgb;

    vec2 st = vec2((PANTS_BOX.y - vLocal.x) / (PANTS_BOX.y - PANTS_BOX.x), (PANTS_BOX.w - vLocal.y) / (PANTS_BOX.w - PANTS_BOX.z));
    vec4 pants = texture2D(u_PantsTexture, clamp(st, 0.0, 1.0));
    float inside = step(0.0, st.x) * step(st.x, 1.0) * step(0.0, st.y) * step(st.y, 1.0);
    float back = step(vLocal.z, -0.001);
    float cloth = pants.a * inside * back * u_pants;
    base = base * (1.0 - cloth) + pants.rgb * inside * back * u_pants;

    float mark = slapMark(vLocal.xy, CHEEK_L, u_slap.x, u_slap.z) + slapMark(vLocal.xy, CHEEK_R, u_slap.y, u_slap.w);
    base = mix(base, SLAP_COLOR, clamp(mark, 0.0, 1.0) * back * (1.0 - 0.45 * cloth));

    vec3 n = normalize(vec3(world * vec4(vNormal, 0.0)));
    vec3 v = vec3(0.0, 0.0, 1.0);

    vec3 key = normalize(vec3(-0.45, 0.6, 1.0));
    vec3 fill = normalize(vec3(0.7, -0.3, 0.6));
    float diffuse = max(dot(n, key), 0.0) * 0.55 + max(dot(n, fill), 0.0) * 0.2;

    float spec = pow(max(dot(reflect(-key, n), v), 0.0), 28.0) * 0.45;
    spec += pow(max(dot(reflect(-fill, n), v), 0.0), 12.0) * 0.08;
    float rim = pow(1.0 - max(dot(n, v), 0.0), 3.0) * (night ? 0.22 : 0.12);

    vec3 color = base * (0.5 + diffuse);
    color = mix(color, vec3(1.0), clamp(spec + rim, 0.0, 1.0));

    if (u_glitter > 0.0) {
        vec2 cell = floor(vLocal.xy * 3.0);
        float h = fract(sin(dot(cell, vec2(12.9898, 78.233))) * 43758.5453);
        float twinkle = pow(max(0.0, sin(time * 3.0 + h * 40.0)), 12.0) * step(0.55, h);
        color += vec3(twinkle) * cloth * u_glitter;
    }

    gl_FragColor = vec4(color, 1.0);
}
