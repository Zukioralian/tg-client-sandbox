package org.telegram.ui.Opexgram;

public final /* synthetic */ class mv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ ia1 c;

    public /* synthetic */ mv6(nv6 nv6Var, ia1 ia1Var, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = ia1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nv6 nv6Var = this.b;
                ia1 ia1Var = this.c;
                ov6 ov6Var = nv6Var.b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) ov6Var).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1015, new ta1(K, ia1Var, (byte) 22));
                break;
            default:
                nv6 nv6Var2 = this.b;
                ia1 ia1Var2 = this.c;
                synchronized (ia1Var2) {
                }
                ov6 ov6Var2 = nv6Var2.b;
                String str2 = et6.a;
                xr1 xr1Var = ((sr1) ov6Var2).a;
                xa1 xa1Var2 = xr1Var.s;
                wc H = xa1Var2.H((uk3) xa1Var2.d.e);
                xa1Var2.L(H, 1020, new rs0(H, ia1Var2, (byte) 14));
                xr1Var.S = null;
                break;
        }
    }
}
