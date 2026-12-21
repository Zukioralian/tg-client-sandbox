package org.telegram.ui.Opexgram;

public final /* synthetic */ class ij3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;
    public final /* synthetic */ ky4 c;

    public /* synthetic */ ij3(pj3 pj3Var, ky4 ky4Var, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = ky4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky4 ky4Var = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                pj3Var.o.H(pj3Var.E(ky4Var));
                pj3Var.k.s(ky4Var.i().a(17) ? ky4Var.q0() : kg6.a);
                break;
            default:
                pj3Var.o.H(pj3Var.E(ky4Var));
                break;
        }
    }
}
