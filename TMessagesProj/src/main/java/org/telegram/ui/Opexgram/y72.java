package org.telegram.ui.Opexgram;

public final /* synthetic */ class y72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ y72(eo1 eo1Var, int i, byte b) {
        this.a = b;
        this.b = eo1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eo1 eo1Var = this.b;
        switch (b) {
            case 0:
                ch3 ch3Var = ((a82) ((di) eo1Var.f).d).d;
                if (ch3Var != null) {
                    ch3Var.j(i);
                    break;
                }
                break;
            default:
                ch3 ch3Var2 = ((a82) ((di) eo1Var.f).d).d;
                if (ch3Var2 != null) {
                    ch3Var2.k(i);
                    break;
                }
                break;
        }
    }
}
