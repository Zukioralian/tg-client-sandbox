package org.telegram.ui.Opexgram;

public final class zi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej4 b;

    public /* synthetic */ zi4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                if (!ej4Var.L && ej4Var.M) {
                    ej4Var.C();
                    if (ej4Var.n() && !ej4Var.e(ej4Var.C)) {
                        if (!ej4Var.F) {
                            ej4Var.d(ej4Var.C);
                        }
                        if (ej4Var.a.isActive()) {
                            ej4Var.y(64L);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (!ej4Var.L && !ej4Var.M && !ej4Var.E) {
                    ej4Var.c(ej4Var.C);
                    ej4Var.x();
                    break;
                }
                break;
            default:
                ej4Var.c(ej4Var.C);
                break;
        }
    }
}
