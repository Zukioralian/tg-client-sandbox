package org.telegram.ui.Opexgram;

import java.util.Arrays;

public final class ck {
    public final int a;
    public final dk b;
    public final boolean c;
    public final double d;
    public final int e;
    public final float[] f;
    public float[] g = new float[8192];
    public int h;
    public long i;
    public double j;

    public ck(int i, dk dkVar) {
        this.a = i;
        this.b = dkVar;
        this.c = i == 16000;
        double d = i;
        this.d = d / 16000.0d;
        double min = Math.min(1.0d, 16000.0d / d) * 0.95d;
        int ceil = (int) Math.ceil(8.0d / min);
        this.e = ceil;
        this.f = new float[(ceil << 7) + 1];
        for (int i2 = 0; i2 < this.f.length; i2++) {
            double d2 = (i2 / 64.0d) - this.e;
            double d3 = min * 3.141592653589793d * d2;
            this.f[i2] = (float) ((d2 == 0.0d ? 1.0d : Math.sin(d3) / d3) * min * (Math.cos((d2 * 3.141592653589793d) / this.e) + 1.0d) * 0.5d);
        }
    }

    public final void a(float[] fArr, int i) {
        boolean z = this.c;
        dk dkVar = this.b;
        int i2 = 0;
        if (z) {
            while (i2 < i) {
                dkVar.a(fArr[i2]);
                i2++;
            }
            return;
        }
        int i3 = this.h + i;
        float[] fArr2 = this.g;
        if (i3 > fArr2.length) {
            fArr2 = Arrays.copyOf(fArr2, Math.max(fArr2.length << 1, i3));
            this.g = fArr2;
        }
        System.arraycopy(fArr, 0, fArr2, this.h, i);
        int i4 = this.h + i;
        this.h = i4;
        long j3 = this.i + i4;
        while (true) {
            long floor = (long) Math.floor(this.j);
            long e = this.e;
            long j4 = floor + e;
            if (j4 >= j3) {
                break;
            }
            long j6 = floor - e + 1;
            double d = 0.0d;
            while (j6 <= j4) {
                if (j6 >= this.i) {
                    int filterIdx = (int) ((((this.j - j6) + e) * 64.0d) + 0.5d);
                    d += this.g[(int) (j6 - this.i)] * this.f[filterIdx];
                }
                j6++;
            }
            dkVar.a((float) d);
            this.j += this.d;
        }
        long floor2 = (((long) Math.floor(this.j)) - e) + 1;
        long j9 = this.i;
        if (floor2 > j9) {
            int min = (int) Math.min(this.h, floor2 - j9);
            float[] fArr3 = this.g;
            System.arraycopy(fArr3, min, fArr3, 0, this.h - min);
            this.h -= min;
            this.i += min;
        }
    }
}
