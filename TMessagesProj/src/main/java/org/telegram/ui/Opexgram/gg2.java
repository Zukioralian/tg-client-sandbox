package org.telegram.ui.Opexgram;

public final class gg2 implements Runnable {
    public final byte a;
    public final jg2 b;

    public gg2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.C();
                break;
            default:
                for (gj5 gj5Var : jg2Var.H) {
                    gj5Var.D(jg2Var.g0);
                }
                jg2Var.O = true;
                jg2Var.C();
                break;
        }
    }
}
