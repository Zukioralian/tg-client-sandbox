package org.telegram.ui.Opexgram;

public final class g01 extends f01 implements pm5 {
    public final long i;
    public final long j;

    public g01(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        super(j, j2, i, i2, z, z2);
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // pm5
    public final long a() {
        return this.j;
    }

    @Override // pm5
    public final long b(long j) {
        return ((Math.max(0L, j - this.b) << 3) * 1000000) / this.e;
    }

    @Override // pm5
    public final long c() {
        return this.b;
    }

    @Override // f01, lm5
    public final km5 f(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                nm5 nm5Var = new nm5(Math.max(0L, j2 - (((Math.max(0L, (j4 + j5) - j5) << 3) * 1000000) / this.e)), Math.max(j5, j3 - j4));
                return new km5(nm5Var, nm5Var);
            }
        }
        return super.f(j);
    }

    @Override // pm5
    public final int g() {
        return this.e;
    }

    @Override // f01, lm5
    public final long h() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
