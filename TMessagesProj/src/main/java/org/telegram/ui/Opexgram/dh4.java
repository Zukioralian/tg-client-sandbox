package org.telegram.ui.Opexgram;

public final /* synthetic */ class dh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh4 b;

    public /* synthetic */ dh4(eh4 eh4Var, byte b) {
        this.a = b;
        this.b = eh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh4 eh4Var = this.b;
        switch (b) {
            case 0:
                eh4Var.c(false);
                break;
            default:
                eh4Var.d(false);
                break;
        }
    }
}
