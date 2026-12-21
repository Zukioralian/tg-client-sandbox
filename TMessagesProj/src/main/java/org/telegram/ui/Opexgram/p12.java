package org.telegram.ui.Opexgram;

public final /* synthetic */ class p12 implements o54 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ p12(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // o54
    public final void a(fy0 fy0Var) {
        byte b = this.a;
        fy0 fy0Var2 = this.b;
        switch (b) {
            case 0:
                q12 q12Var = ((r12) fy0Var2).mFragments.a;
                q12Var.d.b(q12Var, q12Var, null);
                break;
            default:
                fy0Var2.c();
                break;
        }
    }
}
