package org.telegram.ui.Opexgram;
import java.util.List;

public final /* synthetic */ class wj3 implements lk3, mk3, m01 {
    public final /* synthetic */ rk3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ wj3(rk3 rk3Var, int i, int i2) {
        this.a = rk3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // m01
    public final void accept(Object obj) {
        rk3 rk3Var = this.a;
        ((wi3) rk3Var.a.get()).getClass();
        pk3 pk3Var = rk3Var.n;
        if (pk3Var != null) {
            pk3Var.setFixedSize(this.b, this.c);
        }
    }

    public final void b(ky4 ky4Var, rh3 rh3Var, List list) {
        rk3 rk3Var = this.a;
        ky4Var.E(rk3Var.f(rh3Var, ky4Var, this.b), rk3Var.f(rh3Var, ky4Var, this.c), list);
    }

    @Override // lk3
    public final void c(ky4 ky4Var, rh3 rh3Var) {
        rk3 rk3Var = this.a;
        ky4Var.I(rk3Var.f(rh3Var, ky4Var, this.b), rk3Var.f(rh3Var, ky4Var, this.c));
    }
}
