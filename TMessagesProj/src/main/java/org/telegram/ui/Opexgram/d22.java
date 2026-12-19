package org.telegram.ui.Opexgram;
import android.content.res.Configuration;
public final class d22 implements n01 {
    public final byte a;
    public final l22 b;

    public d22(l22 l22Var, byte b) {
        this.a = b;
        this.b = l22Var;
    }

    @Override // n01
    public final void accept(Object obj) {
        byte b = this.a;
        l22 l22Var = this.b;
        switch (b) {
            case 0:
                Configuration configuration = (Configuration) obj;
                if (l22Var.I()) {
                    l22Var.h(false, configuration);
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (l22Var.I() && num.intValue() == 80) {
                    l22Var.l(false);
                }
                break;
            case 2:
                qx3 qx3Var = (qx3) obj;
                if (l22Var.I()) {
                    l22Var.m(qx3Var.a, false);
                }
                break;
            default:
                lw4 lw4Var = (lw4) obj;
                if (l22Var.I()) {
                    l22Var.r(lw4Var.a, false);
                }
                break;
        }
    }
}
