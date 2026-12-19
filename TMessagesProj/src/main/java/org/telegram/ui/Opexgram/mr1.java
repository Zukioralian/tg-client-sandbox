package org.telegram.ui.Opexgram;

public final /* synthetic */ class mr1 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr1 b;

    public /* synthetic */ mr1(xr1 xr1Var, byte b) {
        this.a = b;
        this.b = xr1Var;
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        xr1 xr1Var = this.b;
        xx4 xx4Var = (xx4) obj;
        switch (b) {
            case 2:
                xx4Var.C(xr1Var.P);
                break;
            default:
                xx4Var.y(xr1Var.R);
                break;
        }
    }
}
