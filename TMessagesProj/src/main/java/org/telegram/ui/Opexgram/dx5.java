package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

public final class dx5 implements cx5 {
    public final short[] a;
    public short[] b;
    public short[] c;
    public short[] d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ex5 h;

    public dx5(ex5 ex5Var) {
        this.h = ex5Var;
        int i = ex5Var.h;
        this.a = new short[i];
        int i2 = i * ex5Var.b;
        this.b = new short[i2];
        this.c = new short[i2];
        this.d = new short[i2];
    }

    @Override // cx5
    public final void a(int i, ByteBuffer byteBuffer) {
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.b;
        ex5 ex5Var = this.h;
        asShortBuffer.get(sArr, ex5Var.j * ex5Var.b, i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // cx5
    public final void b(int i, ByteBuffer byteBuffer) {
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.c;
        int i2 = this.h.b;
        asShortBuffer.put(sArr, 0, i * i2);
        byteBuffer.position(((i << 1) * i2) + byteBuffer.position());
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
            short[] sArr = this.c;
            int i4 = (ex5Var.k * i3) + i2;
            short[] sArr2 = this.d;
            int i5 = (i * i3) + i2;
            short s = sArr2[i5];
            short s2 = sArr2[i5 + i3];
            long j3 = ex5Var.n * j;
            int m = ex5Var.m;
            long j4 = (m + 1) * j2;
            long j5 = j4 - j3;
            long j6 = j4 - (m * j2);
            sArr[i4] = (short) ((((j6 - j5) * s2) + (s * j5)) / j6);
            i2++;
        }
    }

    @Override // cx5
    public final void d(int i, int i2) {
        for (int i3 = 0; i3 < this.h.b * i2; i3++) {
            this.b[i + i3] = 0;
        }
    }

    @Override // cx5
    public final void e(int i, int i2) {
        short[] sArr = this.b;
        ex5 ex5Var = this.h;
        int i3 = ex5Var.h / i2;
        int i4 = ex5Var.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.a[i7] = (short) (i8 / i5);
        }
    }

    @Override // cx5
    public final int f(int i, int i2, int i3) {
        return s(this.b, i, i2, i3);
    }

    @Override // cx5
    public final void flush() {
        this.g = 0;
        this.e = 0;
        this.f = 0;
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
        int i = this.e;
        return i != 0 && this.h.p != 0 && this.f <= i * 3 && (i << 1) > this.g * 3;
    }

    @Override // cx5
    public final Object l() {
        return this.d;
    }

    @Override // cx5
    public final void m(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = this.c;
        short[] sArr2 = this.b;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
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
        return 2;
    }

    @Override // cx5
    public final void p(int i) {
        this.b = r(this.b, this.h.j, i);
    }

    @Override // cx5
    public final int q(int i, int i2) {
        return s(this.a, 0, i, i2);
    }

    public final short[] r(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.h.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public final int s(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.h.b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i7 < i6 * i2) {
                i7 = i2;
                i6 = i9;
            }
            if (i9 * i5 > i8 * i2) {
                i5 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.e = i6 / i7;
        this.f = i8 / i5;
        return i7;
    }
}
