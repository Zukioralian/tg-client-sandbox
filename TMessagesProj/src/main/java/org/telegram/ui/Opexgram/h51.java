package org.telegram.ui.Opexgram;

public final /* synthetic */ class h51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j51 b;
    public final /* synthetic */ f62 c;

    public /* synthetic */ h51(j51 j51Var, f62 f62Var, byte b) {
        this.a = b;
        this.b = j51Var;
        this.c = f62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f62 f62Var = this.c;
        j51 j51Var = this.b;
        switch (b) {
            case 0:
                j51Var.e().onError(f62Var);
                break;
            case 1:
                j51Var.e().onError(f62Var);
                break;
            default:
                j51Var.e().onError(f62Var);
                break;
        }
    }
}
