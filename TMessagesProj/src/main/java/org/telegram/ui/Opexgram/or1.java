package org.telegram.ui.Opexgram;

public final /* synthetic */ class or1 implements lx2, nk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ or1(rk3 rk3Var, int i, ok3 ok3Var) {
        this.b = rk3Var;
        this.a = (byte) (i);
        this.c = ok3Var;
    }

    public final void a(rh3 rh3Var, int i) {
        ((rk3) this.b).q(rh3Var, i, this.a, (ok3) this.c);
    }

    public final void invoke(Object obj) {
        yx4 yx4Var = (yx4) this.b;
        yx4 yx4Var2 = (yx4) this.c;
        xx4 xx4Var = (xx4) obj;
        byte b = this.a;
        xx4Var.f(b);
        xx4Var.onPositionDiscontinuity(yx4Var, yx4Var2, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ or1(yx4 yx4Var, yx4 yx4Var2, int i) {
        this.a = (byte) (i);
        this.b = yx4Var;
        this.c = yx4Var2;
    }
}
