package org.telegram.ui.Opexgram;

public final class k87 implements pm5 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public k87(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = ww8.a(j3 - i, j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // pm5
    public final long a() {
        return this.f;
    }

    @Override // pm5
    public final long b(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int f = et6.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (f * j3) / 100;
        long j5 = jArr[f];
        int i = f + 1;
        long j6 = (j3 * i) / 100;
        long r0 = f == 99 ? 256L : jArr[i];
        return Math.round((j5 == r0 ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // pm5
    public final long c() {
        return this.a + this.b;
    }

    @Override // lm5
    public final boolean d() {
        return this.g != null;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        double d;
        double d2;
        boolean d3 = d();
        int i = this.b;
        long j2 = this.a;
        if (!d3) {
            nm5 nm5Var = new nm5(0L, j2 + i);
            return new km5(nm5Var, nm5Var);
        }
        long j3 = et6.j(j, 0L, this.c);
        double d4 = (j3 * 100.0d) / this.c;
        double d5 = 0.0d;
        if (d4 <= 0.0d) {
            d = 256.0d;
        } else if (d4 >= 100.0d) {
            d = 256.0d;
            d5 = 256.0d;
        } else {
            int i2 = (int) d4;
            long[] jArr = this.g;
            jArr.getClass();
            double d6 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d5 = ((d2 - d6) * (d4 - i2)) + d6;
        }
        long j4 = this.e;
        nm5 nm5Var2 = new nm5(j3, j2 + et6.j(Math.round((d5 / d) * j4), i, j4 - 1));
        return new km5(nm5Var2, nm5Var2);
    }

    @Override // pm5
    public final int g() {
        return this.d;
    }

    @Override // lm5
    public final long h() {
        return this.c;
    }
}
