package org.telegram.ui.Opexgram;

public final /* synthetic */ class lo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po b;
    public final /* synthetic */ ia1 c;

    public /* synthetic */ lo(po poVar, ia1 ia1Var, byte b) {
        this.a = b;
        this.b = poVar;
        this.c = ia1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                po poVar = this.b;
                ia1 ia1Var = this.c;
                synchronized (ia1Var) {
                }
                qo qoVar = poVar.b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc H = xa1Var.H((uk3) xa1Var.d.e);
                xa1Var.L(H, 1013, new ta1(H, (Object) ia1Var, (byte) 13));
                break;
            default:
                po poVar2 = this.b;
                ia1 ia1Var2 = this.c;
                qo qoVar2 = poVar2.b;
                String str2 = et6.a;
                xa1 xa1Var2 = ((sr1) qoVar2).a.s;
                wc K = xa1Var2.K();
                xa1Var2.L(K, 1007, new ta1(K, (Object) ia1Var2, (byte) 8));
                break;
        }
    }
}
