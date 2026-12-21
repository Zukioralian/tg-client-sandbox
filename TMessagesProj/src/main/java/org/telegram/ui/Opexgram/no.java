package org.telegram.ui.Opexgram;

public final /* synthetic */ class no implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po b;
    public final /* synthetic */ dc9 c;

    public /* synthetic */ no(po poVar, dc9 dc9Var, byte b) {
        this.a = b;
        this.b = poVar;
        this.c = dc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc9 dc9Var = this.c;
        po poVar = this.b;
        switch (b) {
            case 0:
                qo qoVar = poVar.b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1032, new wa1(K, dc9Var, (byte) 5));
                break;
            default:
                qo qoVar2 = poVar.b;
                String str2 = et6.a;
                xa1 xa1Var2 = ((sr1) qoVar2).a.s;
                wc K2 = xa1Var2.K();
                xa1Var2.L(K2, 1031, new ta1(K2, dc9Var, (byte) 18));
                break;
        }
    }
}
