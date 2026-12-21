package org.telegram.ui.Opexgram;

public final /* synthetic */ class ko implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ko(po poVar, Exception exc, byte b) {
        this.a = b;
        this.b = poVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        po poVar = this.b;
        switch (b) {
            case 0:
                qo qoVar = poVar.b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1029, new ta1(K, exc, (byte) 3));
                break;
            default:
                qo qoVar2 = poVar.b;
                String str2 = et6.a;
                xa1 xa1Var2 = ((sr1) qoVar2).a.s;
                wc K2 = xa1Var2.K();
                xa1Var2.L(K2, 1014, new ta1(K2, exc, (byte) 25));
                break;
        }
    }
}
