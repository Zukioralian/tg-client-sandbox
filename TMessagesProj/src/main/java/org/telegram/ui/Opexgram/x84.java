package org.telegram.ui.Opexgram;

public final /* synthetic */ class x84 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y84 b;

    public /* synthetic */ x84(y84 y84Var, byte b) {
        this.a = b;
        this.b = y84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y84 y84Var = this.b;
        switch (b) {
            case 0:
                y84Var.p0(false);
                break;
            default:
                y84Var.s0();
                break;
        }
    }
}
