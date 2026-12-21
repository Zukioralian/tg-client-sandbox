package org.telegram.ui.Opexgram;

public abstract class al8 {
    public static float a(float f, int i) {
        float b = qw3.b(f);
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            float f2 = 1.0f - b;
            return nv1.b(f2, f2, f2, 1.0f);
        }
        if (i == 3) {
            float f3 = b - 1.0f;
            return yz4.A(f3, 1.70158f, f3, (2.70158f * f3 * f3 * f3) + 1.0f);
        }
        if (i == 4) {
            if (b <= 0.0f || b >= 1.0f) {
                return b;
            }
            double d = b;
            return (float) ((Math.sin(((d * 10.0d) - 0.75d) * 2.0943951023931953d) * Math.pow(2.0d, (-10.0d) * d)) + 1.0d);
        }
        if (i != 5) {
            float f4 = 1.0f - b;
            return 1.0f - ((((f4 * f4) * f4) * f4) * f4);
        }
        if (b < 0.36363637f) {
            return 7.5625f * b * b;
        }
        if (b < 0.72727275f) {
            float f5 = b - 0.54545456f;
            return yz4.A(f5, 7.5625f, f5, 0.75f);
        }
        if (b < 0.90909094f) {
            float f6 = b - 0.8181818f;
            return yz4.A(f6, 7.5625f, f6, 0.9375f);
        }
        float f7 = b - 0.95454544f;
        return yz4.A(f7, 7.5625f, f7, 0.984375f);
    }

    public static float b(float f, int i) {
        if (i != 4 && i != 5) {
            i = 3;
        }
        return Math.max(0.0f, a(f, i));
    }
}
