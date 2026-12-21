package org.telegram.ui.Opexgram;

public final /* synthetic */ class el1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl1 b;
    public final /* synthetic */ hl1 c;

    public /* synthetic */ el1(gl1 gl1Var, hl1 hl1Var, byte b) {
        this.a = b;
        this.b = gl1Var;
        this.c = hl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hl1 hl1Var = this.c;
        gl1 gl1Var = this.b;
        switch (b) {
            case 0:
                hl1Var.B(gl1Var.a, gl1Var.b);
                break;
            default:
                hl1Var.v(gl1Var.a, gl1Var.b);
                break;
        }
    }
}
