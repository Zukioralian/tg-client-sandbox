package org.telegram.ui.Opexgram;
import java.util.List;

public final /* synthetic */ class zj3 implements lk3, mk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zj3(rk3 rk3Var, int i, byte b) {
        this.a = b;
        this.b = rk3Var;
        this.c = i;
    }

    public final void b(ky4 ky4Var, rh3 rh3Var, List list) {
        byte b = this.a;
        int i = this.c;
        rk3 rk3Var = this.b;
        switch (b) {
            case 1:
                ky4Var.S(rk3Var.f(rh3Var, ky4Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ky4Var.E(rk3Var.f(rh3Var, ky4Var, i), rk3Var.f(rh3Var, ky4Var, i + 1), list);
                    break;
                } else {
                    ky4Var.s0(rk3Var.f(rh3Var, ky4Var, i), (zd3) list.get(0));
                    break;
                }
            default:
                ky4Var.S(rk3Var.f(rh3Var, ky4Var, i), list);
                break;
        }
    }

    @Override // lk3
    public final void c(ky4 ky4Var, rh3 rh3Var) {
        byte b = this.a;
        int i = this.c;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                ky4Var.P(rk3Var.f(rh3Var, ky4Var, i));
                break;
            default:
                ky4Var.H(rk3Var.f(rh3Var, ky4Var, i));
                break;
        }
    }
}
