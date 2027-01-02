package org.telegram.ui.Opexgram;

public final /* synthetic */ class qk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk6 b;

    public qk6(rk6 rk6Var, byte b) {
        this.a = b;
        this.b = rk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rk6 rk6Var = this.b;
        switch (b) {
            case 0:
                rk6Var.c(false);
                break;
            default:
                rk6Var.a();
                break;
        }
    }
}
