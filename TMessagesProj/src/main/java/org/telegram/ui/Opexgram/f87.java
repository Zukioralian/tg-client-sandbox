package org.telegram.ui.Opexgram;

public abstract class f87 extends ry0 {
    public final wk3 k;

    public f87(wk3 wk3Var) {
        this.k = wk3Var;
    }

    public void A(kg6 kg6Var) {
        p(new p33(kg6Var, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // wk3
    public boolean a(zd3 zd3Var) {
        return this.k.a(zd3Var);
    }

    @Override // wk3
    public final zd3 b() {
        return this.k.b();
    }

    @Override // bv, wk3
    public boolean d() {
        return this.k.d();
    }

    @Override // bv, wk3
    public kg6 e() {
        return this.k.e();
    }

    @Override // wk3
    public void f(zd3 zd3Var) {
        this.k.f(zd3Var);
    }

    @Override // bv
    public final void o(um6 um6Var) {
        this.j = et6.q(null);
        B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0
    public final uk3 u(Integer num, uk3 uk3Var) {
        return z(uk3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0
    public final int w(Integer num, int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0
    public final void x(Integer num, bv bvVar, kg6 kg6Var) {
        A(kg6Var);
    }

    public uk3 z(uk3 uk3Var) {
        return uk3Var;
    }
}
