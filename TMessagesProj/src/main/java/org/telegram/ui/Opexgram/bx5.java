package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

public final class bx5 implements cx5 {
    public final float[] a;
    public float[] b;
    public float[] c;
    public float[] d;
    public double e;
    public double f;
    public double g;
    public final /* synthetic */ ex5 h;

    public bx5(ex5 ex5Var) {
        this.h = ex5Var;
        int i = ex5Var.h;
        this.a = new float[i];
        int i2 = i * ex5Var.b;
        this.b = new float[i2];
        this.c = new float[i2];
        this.d = new float[i2];
    }

    @Override // cx5
    public final void a(int i, ByteBuffer byteBuffer) {
        FloatBuffer asFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.b;
        ex5 ex5Var = this.h;
        asFloatBuffer.get(fArr, ex5Var.j * ex5Var.b, i / 4);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // cx5
    public final void b(int i, ByteBuffer byteBuffer) {
        FloatBuffer asFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.c;
        int i2 = this.h.b;
        asFloatBuffer.put(fArr, 0, i * i2);
        byteBuffer.position(((i << 2) * i2) + byteBuffer.position());
    }

    @Override // cx5
    public final void c(int i, long j, long j2) {
        int i2 = 0;
        while (true) {
            ex5 ex5Var = this.h;
            int i3 = ex5Var.b;
            if (i2 >= i3) {
                return;
            }
            float[] fArr = this.c;
            int i4 = (ex5Var.k * i3) + i2;
            float[] fArr2 = this.d;
            int i5 = (i * i3) + i2;
            float f = fArr2[i5];
            float f2 = fArr2[i5 + i3];
            long j3 = ex5Var.n * j;
            long j4 = (r1 + 1) * j2;
            long j5 = j4 - j3;
            fArr[i4] = (((r10 - j5) * f2) + (j5 * f)) / (j4 - (ex5Var.m * j2));
            i2++;
        }
    }

    @Override // cx5
    public final void d(int i, int i2) {
        for (int i3 = 0; i3 < this.h.b * i2; i3++) {
            this.b[i + i3] = 0.0f;
        }
    }

    @Override // cx5
    public final void e(int i, int i2) {
        ex5 ex5Var = this.h;
        int i3 = ex5Var.h / i2;
        int i4 = ex5Var.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            double d = 0.0d;
            for (int i8 = 0; i8 < i5; i8++) {
                d += this.b[(i7 * i5) + i6 + i8];
            }
            this.a[i7] = (float) (d / i5);
        }
    }

    @Override // cx5
    public final int f(int i, int i2, int i3) {
        return s(i, this.b, i2, i3);
    }

    @Override // cx5
    public final void flush() {
        this.g = 0.0d;
        this.e = 0.0d;
        this.f = 0.0d;
    }

    @Override // cx5
    public final void g() {
        this.g = this.e;
    }

    @Override // cx5
    public final Object h() {
        return this.b;
    }

    @Override // cx5
    public final Object i() {
        return this.c;
    }

    @Override // cx5
    public final void j(int i) {
        this.c = r(this.c, this.h.k, i);
    }

    @Override // cx5
    public final boolean k() {
        double d = this.e;
        return d != 0.0d && this.h.p != 0 && this.f <= d * 3.0d && d * 2.0d > this.g * 3.0d;
    }

    @Override // cx5
    public final Object l() {
        return this.d;
    }

    @Override // cx5
    public final void m(int i, int i2, int i3, int i4, int i5) {
        float[] fArr = this.c;
        float[] fArr2 = this.b;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                fArr[i7] = ((fArr2[i8] * i10) + (fArr2[i9] * (i - i10))) / i;
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    @Override // cx5
    public final void n(int i) {
        this.d = r(this.d, this.h.l, i);
    }

    @Override // cx5
    public final int o() {
        return 4;
    }

    @Override // cx5
    public final void p(int i) {
        this.b = r(this.b, this.h.j, i);
    }

    @Override // cx5
    public final int q(int i, int i2) {
        return s(0, this.a, i, i2);
    }

    public final float[] r(float[] fArr, int i, int i2) {
        int length = fArr.length;
        int i3 = this.h.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? fArr : Arrays.copyOf(fArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public final int s(int i, float[] fArr, int i2, int i3) {
        int i4 = this.h.b * i;
        double d = 1.0d;
        int i5 = 0;
        double d2 = 0.0d;
        int i6 = 255;
        int i7 = i2;
        while (i7 <= i3) {
            double d3 = 0.0d;
            for (int i8 = 0; i8 < i7; i8++) {
                d3 += Math.abs(fArr[i4 + i8] - fArr[(i4 + i7) + i8]);
            }
            int i9 = i4;
            double d4 = i7;
            if (i5 * d3 < d * d4) {
                i5 = i7;
                d = d3;
            }
            if (i6 * d3 > d4 * d2) {
                i6 = i7;
                d2 = d3;
            }
            i7++;
            i4 = i9;
        }
        this.e = d / i5;
        this.f = d2 / i6;
        return i5;
    }
}
