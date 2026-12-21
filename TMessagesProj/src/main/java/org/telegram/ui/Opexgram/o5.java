package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;

public final class o5 extends mm3 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ r5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(r5 r5Var, Context context, fa6 fa6Var, View view) {
        super(context, fa6Var, view, false, 2130968608, 0);
        this.m = r5Var;
        if ((fa6Var.A.x & 32) != 32) {
            View view2 = r5Var.n;
            this.e = view2 == null ? (View) r5Var.l : view2;
        }
        w72 w72Var = r5Var.I;
        this.h = w72Var;
        jm3 jm3Var = this.i;
        if (jm3Var != null) {
            jm3Var.g(w72Var);
        }
    }

    @Override // mm3
    public final void c() {
        byte b = this.l;
        r5 r5Var = this.m;
        switch (b) {
            case 0:
                r5Var.F = null;
                super.c();
                break;
            default:
                zl3 zl3Var = r5Var.c;
                if (zl3Var != null) {
                    zl3Var.c(true);
                }
                r5Var.E = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(r5 r5Var, Context context, zl3 zl3Var, View view) {
        super(context, zl3Var, view, true, 2130968608, 0);
        this.m = r5Var;
        this.f = 8388613;
        w72 w72Var = r5Var.I;
        this.h = w72Var;
        jm3 jm3Var = this.i;
        if (jm3Var != null) {
            jm3Var.g(w72Var);
        }
    }
}
