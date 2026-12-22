package org.telegram.ui.Opexgram;

public final class gt0 implements ij5 {
    public final ht0 a;
    public final gj5 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ ht0 e;

    public gt0(ht0 ht0Var, ht0 ht0Var2, gj5 gj5Var, int i) {
        this.e = ht0Var;
        this.a = ht0Var2;
        this.b = gj5Var;
        this.c = i;
    }

    @Override // ij5
    public final int a() {
        return 0;
    }

    public final void c() {
        if (this.d) {
            return;
        }
        ht0 ht0Var = this.e;
        gg ggVar = ht0Var.h;
        int[] iArr = ht0Var.b;
        int i = this.c;
        ggVar.g(iArr[i], ht0Var.c[i], 0, null, ht0Var.F);
        this.d = true;
    }

    @Override // ij5
    public final boolean isReady() {
        ht0 ht0Var = this.e;
        return !ht0Var.z() && this.b.t(ht0Var.N);
    }

    @Override // ij5
    public final int m(long j) {
        ht0 ht0Var = this.e;
        if (ht0Var.z()) {
            return 0;
        }
        boolean z = ht0Var.N;
        gj5 gj5Var = this.b;
        int q = gj5Var.q(j, z);
        zu zuVar = ht0Var.H;
        if (zuVar != null) {
            q = Math.min(q, zuVar.c(this.c + 1) - gj5Var.o());
        }
        gj5Var.E(q);
        if (q > 0) {
            c();
        }
        return q;
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        ht0 ht0Var = this.e;
        if (ht0Var.z()) {
            return -3;
        }
        zu zuVar = ht0Var.H;
        gj5 gj5Var = this.b;
        if (zuVar != null && zuVar.c(this.c + 1) <= gj5Var.o()) {
            return -3;
        }
        c();
        return gj5Var.y(v02Var, la1Var, i, ht0Var.N);
    }

    @Override // ij5
    public final void b() {
    }
}
