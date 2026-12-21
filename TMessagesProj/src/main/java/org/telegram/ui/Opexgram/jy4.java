package org.telegram.ui.Opexgram;

public final class jy4 extends kg6 {
    public static final Object j = new Object();
    public final zd3 e;
    public final boolean f;
    public final boolean g;
    public final td3 h;
    public final long i;

    public jy4(ky4 ky4Var) {
        this.e = ky4Var.m();
        this.f = ky4Var.V();
        this.g = ky4Var.m0();
        this.h = ky4Var.H0() ? td3.f : null;
        this.i = et6.T(ky4Var.r());
    }

    @Override // kg6
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        t6 t6Var = t6.c;
        Object obj = j;
        hg6Var.h(obj, obj, 0, this.i, 0L, false);
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return 1;
    }

    @Override // kg6
    public final Object l(int i) {
        return j;
    }

    @Override // kg6
    public final jg6 m(int i, jg6 jg6Var, long j2) {
        jg6Var.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        jg6Var.j = false;
        return jg6Var;
    }

    @Override // kg6
    public final int o() {
        return 1;
    }
}
