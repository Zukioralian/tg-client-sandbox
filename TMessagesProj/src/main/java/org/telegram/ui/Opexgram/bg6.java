package org.telegram.ui.Opexgram;

public final class bg6 implements ij5 {
    public final ij5 a;
    public final long b;

    public bg6(ij5 ij5Var, long j) {
        this.a = ij5Var;
        this.b = j;
    }

    @Override // ij5
    public final int a() {
        return this.a.a();
    }

    @Override // ij5
    public final void b() {
        try {
        this.a.b();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ij5
    public final boolean isReady() {
        return this.a.isReady();
    }

    @Override // ij5
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        int n = this.a.n(v02Var, la1Var, i);
        if (n == -4) {
            la1Var.e += this.b;
        }
        return n;
    }
}
