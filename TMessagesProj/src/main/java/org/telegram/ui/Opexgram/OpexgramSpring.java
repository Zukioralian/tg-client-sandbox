package org.telegram.ui.Opexgram;

/** Port of g53.java: damped spring used by the chat box animation. */
public final class OpexgramSpring {

    public float stiffness;
    public float damping;
    public final float threshold;
    public float current;
    public float target;
    public float velocity;
    public boolean initialized;
    private final float[] state = new float[2];

    public OpexgramSpring(float stiffness, float damping, float threshold) {
        this.stiffness = Math.max(1.0E-4f, stiffness);
        this.damping = Math.max(0.0f, damping);
        this.threshold = Math.max(1.0E-4f, threshold);
    }

    public OpexgramSpring() {
        this(800.0f, 0.6f, 0.01f);
    }

    private static float springPos(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    private static float springVel(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    /** Port of g53.a(target, stiffness, damping, dt, state). */
    public static void step(float target, float stiffness, float damping, float dt, float[] state) {
        float displacement = state[0] - target;
        float velocity = state[1];
        float sqrt = (float) Math.sqrt(stiffness);
        float min = Math.min(damping, 1.0f);
        float newPos;
        float newVel;
        if (min < 1.0f) {
            float sqrt2 = ((float) Math.sqrt(1.0f - (min * min))) * sqrt;
            float f8 = (-min) * sqrt;
            float exp = (float) Math.exp(f8 * dt);
            double d = dt * sqrt2;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float f9 = (((min * sqrt) * displacement) + velocity) / sqrt2;
            newPos = ((f9 * sin) + (displacement * cos)) * exp;
            newVel = (((f9 * cos) - (displacement * sin)) * exp * sqrt2) + (f8 * newPos);
        } else {
            float exp2 = (float) Math.exp((-sqrt) * dt);
            float f10 = (sqrt * displacement) + velocity;
            float f11 = (dt * f10) + displacement;
            newPos = f11 * exp2;
            newVel = (f10 - (sqrt * f11)) * exp2;
        }
        state[0] = target + newPos;
        state[1] = newVel;
    }

    public boolean isAtRest() {
        if (initialized) {
            return current == target && velocity == 0.0f;
        }
        return true;
    }

    /** Port of g53.c(stiffness, damping). */
    public void configure(float stiffness, float damping) {
        this.stiffness = Math.max(1.0E-4f, stiffness);
        this.damping = Math.max(0.0f, damping);
    }

    /** Port of g53.d(): spring is close enough to rest. */
    public boolean isClose() {
        float abs = Math.abs(current - target);
        float f = threshold;
        return abs < f && Math.abs(velocity) < f * 62.5f;
    }

    /** Port of g53.e(value). */
    public void reset(float value) {
        initialized = true;
        current = value;
        target = value;
        velocity = 0.0f;
    }

    /** Port of g53.g(target, dt, animate). */
    public float update(float target, float dt, boolean animate) {
        if (!initialized || !animate || dt <= 0.0f) {
            reset(target);
            return target;
        }
        this.target = target;
        float remaining = Math.min(dt, 0.25f);
        while (remaining > 0.0f) {
            float stepDt = Math.min(remaining, 0.016666668f);
            remaining -= stepDt;
            float[] s = state;
            s[0] = current;
            s[1] = velocity;
            step(this.target, stiffness, damping, stepDt, s);
            current = s[0];
            velocity = s[1];
            if (isClose()) {
                break;
            }
        }
        if (isClose()) {
            current = target;
            velocity = 0.0f;
        }
        return current;
    }
}
