package org.telegram.ui.Opexgram;

public final class mw implements lm5 {
    public final ow a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public mw(ow owVar, long j, long j2, long j3, long j4, long j5) {
        this.a = owVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // lm5
    public final boolean d() {
        return true;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        nm5 nm5Var = new nm5(j, nw.a(this.a.c(j), 0L, this.c, this.d, this.e, this.f));
        return new km5(nm5Var, nm5Var);
    }

    @Override // lm5
    public final long h() {
        return this.b;
    }
}
