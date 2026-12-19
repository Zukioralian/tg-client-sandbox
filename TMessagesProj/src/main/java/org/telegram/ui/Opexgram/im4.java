package org.telegram.ui.Opexgram;

public final /* synthetic */ class im4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm4 b;

    public /* synthetic */ im4(lm4 lm4Var, byte b) {
        this.a = b;
        this.b = lm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lm4 lm4Var = this.b;
        switch (b) {
            case 0:
                lm4Var.h();
                break;
            default:
                gh5 gh5Var = lm4Var.b;
                if (gh5Var != null) {
                    a85 a85Var = gh5Var.T;
                    gh5Var.removeCallbacks(a85Var);
                    gh5Var.postDelayed(a85Var, 1200L);
                }
                lm4Var.h();
                break;
        }
    }
}
