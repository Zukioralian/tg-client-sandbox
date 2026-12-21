package org.telegram.ui.Opexgram;
import android.os.Build;

public final /* synthetic */ class de1 implements gz4 {
    public final /* synthetic */ oe1 a;
    public final /* synthetic */ ie1 b;

    public /* synthetic */ de1(oe1 oe1Var, ie1 ie1Var) {
        this.a = oe1Var;
        this.b = ie1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:

        if (r7.b != false) goto L37;
     */
    @Override // gz4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        lx5 lx5Var;
        t02 t02Var = (t02) obj;
        oe1 oe1Var = this.a;
        oe1Var.getClass();
        if (this.b.A0 && ((bool = oe1Var.k) == null || !bool.booleanValue())) {
            int i = t02Var.N;
            if (i != -1 && i > 2) {
                String str = t02Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                lx5 lx5Var2 = oe1Var.i;
                                if (lx5Var2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (lx5Var = oe1Var.i) == null || !lx5Var.b || !lx5Var.c() || !oe1Var.i.d() || !oe1Var.i.a(oe1Var.j, t02Var)) {
                                return false;
                            }
                            break;
                    }
                }
                if (Build.VERSION.SDK_INT >= 32) {
                }
                return false;
            }
        }
        return true;
    }
}
