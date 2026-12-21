package org.telegram.ui.Opexgram;

public final /* synthetic */ class c45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i45 b;

    public /* synthetic */ c45(i45 i45Var, byte b) {
        this.a = b;
        this.b = i45Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i45 i45Var = this.b;
        switch (b) {
            case 0:
                i45Var.Z = true;
                break;
            case 1:
                i45Var.x();
                break;
            default:
                if (!i45Var.f0) {
                    qe3 qe3Var = i45Var.E;
                    qe3Var.getClass();
                    qe3Var.b(i45Var);
                    break;
                }
                break;
        }
    }
}
