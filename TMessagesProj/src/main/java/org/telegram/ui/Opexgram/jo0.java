package org.telegram.ui.Opexgram;

public final /* synthetic */ class jo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;

    public /* synthetic */ jo0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                mo0Var.l0();
                break;
            case 1:
                mo0Var.v = 0;
                mo0Var.w = 0;
                mo0Var.e.update(true);
                break;
            case 2:
                mo0Var.o0(true);
                break;
            default:
                mo0Var.o0(false);
                break;
        }
    }
}
