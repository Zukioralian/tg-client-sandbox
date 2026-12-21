package org.telegram.ui.Opexgram;

public final /* synthetic */ class d66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e66 b;

    public /* synthetic */ d66(e66 e66Var, byte b) {
        this.a = b;
        this.b = e66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e66 e66Var = this.b;
        switch (b) {
            case 0:
                e66Var.b();
                break;
            default:
                e66Var.b();
                break;
        }
    }
}
