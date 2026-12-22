package org.telegram.ui.Opexgram;

public final /* synthetic */ class lv6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ lv6(nv6 nv6Var, int i, long j) {
        this.b = nv6Var;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                ov6 ov6Var = nv6Var.b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) ov6Var).a.s;
                wc H = xa1Var.H((uk3) xa1Var.d.e);
                xa1Var.L(H, 1018, new ta1(H, i, j));
                break;
            default:
                ov6 ov6Var2 = nv6Var.b;
                String str2 = et6.a;
                xa1 xa1Var2 = ((sr1) ov6Var2).a.s;
                wc H2 = xa1Var2.H((uk3) xa1Var2.d.e);
                xa1Var2.L(H2, 1021, new ta1(H2, j, i));
                break;
        }
    }

    public /* synthetic */ lv6(nv6 nv6Var, long j, int i) {
        this.b = nv6Var;
        this.c = j;
        this.d = i;
    }
}
