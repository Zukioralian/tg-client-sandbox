package org.telegram.ui.Opexgram;

public final /* synthetic */ class xi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;

    public /* synthetic */ xi3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                pj3Var.L(new xi3(pj3Var, (byte) 1));
                break;
            default:
                pj3Var.O();
                break;
        }
    }
}
