package org.telegram.ui.Opexgram;

public final /* synthetic */ class io0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;
    public final /* synthetic */ int c;

    public /* synthetic */ io0(mo0 mo0Var, int i, byte b) {
        this.a = b;
        this.b = mo0Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                mo0Var.r = i;
                mo0Var.s = 0;
                mo0Var.e.update(true);
                break;
            default:
                mo0Var.f = i;
                mo0Var.e.update(true);
                break;
        }
    }
}
