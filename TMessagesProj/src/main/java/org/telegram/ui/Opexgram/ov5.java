package org.telegram.ui.Opexgram;

public final class ov5 implements Runnable {
    public final byte a;
    public final fa1 b;

    public ov5(fa1 fa1Var, byte b) {
        this.a = b;
        this.b = fa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fa1 fa1Var = this.b;
        switch (b) {
            case 0:
                fa1Var.a();
                break;
            default:
                fa1Var.b();
                break;
        }
    }
}
