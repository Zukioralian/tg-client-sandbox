package org.telegram.ui.Opexgram;

public final class w63 implements re3, qe3 {
    public final uk3 a;
    public final long b;
    public final di c;
    public wk3 d;
    public re3 e;
    public qe3 f;
    public long h = -9223372036854775807L;
    public boolean l;

    public w63(uk3 uk3Var, di diVar, long j) {
        this.a = uk3Var;
        this.c = diVar;
        this.b = j;
    }

    @Override // qe3
    public final void a(re3 re3Var) {
        qe3 qe3Var = this.f;
        String str = et6.a;
        qe3Var.a(this);
    }

    @Override // zq5
    public final void b(ar5 ar5Var) {
        qe3 qe3Var = this.f;
        String str = et6.a;
        qe3Var.b(this);
    }

    public final void c(uk3 uk3Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        wk3 wk3Var = this.d;
        wk3Var.getClass();
        re3 g = wk3Var.g(uk3Var, this.c, j);
        this.e = g;
        if (this.l) {
            g.e();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // re3
    public final long d(is1[] is1VarArr, boolean[] zArr, ij5[] ij5VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.d(is1VarArr, zArr, ij5VarArr, zArr2, j);
    }

    @Override // re3
    public final void e() {
        this.l = true;
        re3 re3Var = this.e;
        if (re3Var != null) {
            re3Var.e();
        }
    }

    @Override // ar5
    public final long g() {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.g();
    }

    @Override // re3
    public final long h(long j, mm5 mm5Var) {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.h(j, mm5Var);
    }

    @Override // re3
    public final void i() throws java.io.IOException {
        re3 re3Var = this.e;
        if (re3Var != null) {
            re3Var.i();
            return;
        }
        wk3 wk3Var = this.d;
        if (wk3Var != null) {
            wk3Var.c();
        }
    }

    @Override // ar5
    public final boolean isLoading() {
        re3 re3Var = this.e;
        return re3Var != null && re3Var.isLoading();
    }

    @Override // re3
    public final long k(long j) {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.k(j);
    }

    @Override // re3
    public final void l(long j) {
        re3 re3Var = this.e;
        String str = et6.a;
        re3Var.l(j);
    }

    @Override // re3
    public final long o() {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.o();
    }

    @Override // re3
    public final void q(qe3 qe3Var, long j) {
        this.f = qe3Var;
        re3 re3Var = this.e;
        if (re3Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            re3Var.q(this, j2);
        }
    }

    @Override // re3
    public final cm6 r() {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.r();
    }

    @Override // ar5
    public final boolean s(zy2 zy2Var) {
        re3 re3Var = this.e;
        return re3Var != null && re3Var.s(zy2Var);
    }

    @Override // ar5
    public final long t() {
        re3 re3Var = this.e;
        String str = et6.a;
        return re3Var.t();
    }

    @Override // ar5
    public final void u(long j) {
        re3 re3Var = this.e;
        String str = et6.a;
        re3Var.u(j);
    }
}
