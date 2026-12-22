package org.telegram.ui.Opexgram;

public final class mk2 implements pm5 {
    public final long a;
    public final long b;
    public final int c;
    public final lk2 d;

    public mk2(long j, long j2, long j3) {
        this.d = new lk2(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = ww8.a(j3 - j2, j);
    }

    @Override // pm5
    public final long a() {
        return this.b;
    }

    @Override // pm5
    public final long b(long j) {
        lk2 lk2Var = this.d;
        i8 i8Var = lk2Var.b;
        if (i8Var.b == 0) {
            return -9223372036854775807L;
        }
        return i8Var.h(et6.c(lk2Var.a, j));
    }

    @Override // pm5
    public final long c() {
        return this.a;
    }

    @Override // lm5
    public final boolean d() {
        return this.d.d();
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        return this.d.f(j);
    }

    @Override // pm5
    public final int g() {
        return this.c;
    }

    @Override // lm5
    public final long h() {
        return this.d.c;
    }
}
