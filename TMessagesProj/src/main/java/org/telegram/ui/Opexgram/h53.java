package org.telegram.ui.Opexgram;
import android.animation.TimeInterpolator;

public final class h53 implements TimeInterpolator {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public h53(float f, float f2, float f3) {
        float sqrt = (float) Math.sqrt(Math.max(1.0E-4f, f));
        float r7 = Math.max(0.0f, Math.min(0.999f, f2));
        float max = r7 * sqrt;
        this.b = max;
        float sqrt2 = sqrt * ((float) Math.sqrt(1.0f - (r7 * r7)));
        this.c = sqrt2;
        float r8 = (f3 - max) / sqrt2;
        this.d = r8;
        this.a = Math.max(0.12f, Math.min(1.2f, max > 0.0f ? ((float) Math.log(((float) Math.sqrt((r8 * r8) + 1.0f)) / 0.001f)) / max : 1.2f));
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        double d = f * this.a;
        double exp = Math.exp((-this.b) * d);
        double d2 = this.d;
        float f2 = this.c;
        float sin = ((float) (((Math.sin(f2 * d) * d2) - Math.cos(f2 * d)) * exp)) + 1.0f;
        if (sin == 1.0f) {
            return 0.99999f;
        }
        return sin;
    }
}
