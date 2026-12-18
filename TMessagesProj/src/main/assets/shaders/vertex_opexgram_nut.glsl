uniform mat4 uMVPMatrix;
uniform vec3 u_cheekL;
uniform vec3 u_cheekR;

attribute vec2 a_TexCoordinate;
attribute vec3 a_Normal;
attribute vec3 vPosition;

varying vec3 vNormal;
varying vec2 vUV;
varying vec3 vLocal;

const vec2 CHEEK_L = vec2(-6.8, -14.5);
const vec2 CHEEK_R = vec2(6.8, -14.5);
const float CHEEK_RADIUS = 8.5;

float weight(vec2 p, vec2 c) {
    vec2 d = (p - c) / CHEEK_RADIUS;
    float q = max(0.0, 1.0 - dot(d, d));
    return q * q;
}

void main() {
    vec3 p = vPosition;
    if (p.z < 0.0) {
        float side = clamp(0.5 + p.x / 1.2, 0.0, 1.0);
        p += u_cheekL * (weight(p.xy, CHEEK_L) * (1.0 - side)) + u_cheekR * (weight(p.xy, CHEEK_R) * side);
    }
    vUV = a_TexCoordinate;
    vNormal = a_Normal;
    vLocal = vPosition;
    gl_Position = uMVPMatrix * vec4(p, 1.0);
}
