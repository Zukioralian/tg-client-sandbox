package org.telegram.ui.Opexgram;

public final class g53 {
    public float a;
    public float b;
    public final float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final float[] h;

    public g53(float f, float f2, float f3) {
        this.h = new float[2];
        this.a = Math.max(1.0E-4f, f);
        this.b = Math.max(0.0f, f2);
        this.c = Math.max(1.0E-4f, f3);
    }

    public static void a(float f, float f2, float f3, float f4, float[] fArr) {
        float D;
        float f5;
        float f6 = fArr[0] - f;
        float f7 = fArr[1];
        float sqrt = (float) Math.sqrt(f2);
        float min = Math.min(f3, 1.0f);
        if (min < 1.0f) {
            float sqrt2 = ((float) Math.sqrt(1.0f - (min * min))) * sqrt;
            float f8 = (-min) * sqrt;
            float exp = (float) Math.exp(f8 * f4);
            double d = f4 * sqrt2;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float f9 = (((min * sqrt) * f6) + f7) / sqrt2;
            f5 = rq5.C(f9, sin, f6 * cos, exp);
            D = (((f9 * cos) - (f6 * sin)) * exp * sqrt2) + (f8 * f5);
        } else {
            float exp2 = (float) Math.exp((-sqrt) * f4);
            float f10 = (sqrt * f6) + f7;
            float f11 = (f4 * f10) + f6;
            float f12 = f11 * exp2;
            D = rq5.D(sqrt, f11, f10, exp2);
            f5 = f12;
        }
        fArr[0] = f + f5;
        fArr[1] = D;
    }

    public static boolean f(float f, float f2, float f3, float[] fArr) {
        if (f3 > 0.0f) {
            a(f, Math.max(1.0E-4f, f2), 1.0f, Math.min(f3, 0.25f), fArr);
        }
        if (Math.abs(fArr[0] - f) >= 0.002f || Math.abs(fArr[1]) >= 0.125f) {
            return false;
        }
        fArr[0] = f;
        fArr[1] = 0.0f;
        return true;
    }

    public final boolean b() {
        if (this.g) {
            return this.d == this.e && this.f == 0.0f;
        }
        return true;
    }

    public final void c(float f, float f2) {
        this.a = Math.max(1.0E-4f, f);
        this.b = Math.max(0.0f, f2);
    }

    public final boolean d() {
        float abs = Math.abs(this.d - this.e);
        float f = this.c;
        return abs < f && Math.abs(this.f) < f * 62.5f;
    }

    public final void e(float f) {
        this.g = true;
        this.d = f;
        this.e = f;
        this.f = 0.0f;
    }

    public final float g(float f, float f2, boolean z) {
        if (!this.g || !z || f2 <= 0.0f) {
            e(f);
            return f;
        }
        this.e = f;
        float min = Math.min(f2, 0.25f);
        while (min > 0.0f) {
            float min2 = Math.min(min, 0.016666668f);
            min -= min2;
            float f3 = this.d;
            float[] fArr = this.h;
            fArr[0] = f3;
            fArr[1] = this.f;
            a(this.e, this.a, this.b, min2, fArr);
            this.d = fArr[0];
            this.f = fArr[1];
            if (d()) {
                break;
            }
        }
        if (d()) {
            this.d = f;
            this.f = 0.0f;
        }
        return this.d;
    }

    public g53() {
        this(800.0f, 0.6f, 0.01f);
    }
}
