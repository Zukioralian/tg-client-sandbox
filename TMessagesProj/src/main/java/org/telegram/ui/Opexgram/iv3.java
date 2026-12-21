package org.telegram.ui.Opexgram;

public final /* synthetic */ class iv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv3 b;

    public /* synthetic */ iv3(jv3 jv3Var, byte b) {
        this.a = b;
        this.b = jv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jv3 jv3Var = this.b;
        switch (b) {
            case 0:
                jv3Var.l = false;
                jv3Var.b(jv3Var.j);
                break;
            case 1:
                jv3Var.k = false;
                jv3Var.a(jv3Var.i);
                break;
            default:
                jv3Var.d(true);
                break;
        }
    }
}
