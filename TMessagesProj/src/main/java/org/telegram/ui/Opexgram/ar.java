package org.telegram.ui.Opexgram;

public final class ar {
    public short a;
    public short b;
    public float c;
    public long d;
    public long e;
    public long f;
    public float g;
    public int h;

    public final float a(long j) {
        if (j < this.d) {
            return 0.0f;
        }
        long j2 = this.f;
        if (j2 < 0 || j < j2) {
            return gx2.b((float) (j - this.d) / this.a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.g;
        return (gx2.b((float) (j - j2) / this.h, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
