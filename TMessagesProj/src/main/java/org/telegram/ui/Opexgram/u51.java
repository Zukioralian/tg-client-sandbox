package org.telegram.ui.Opexgram;

public final /* synthetic */ class u51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a51 b;
    public final /* synthetic */ f62 c;

    public /* synthetic */ u51(a51 a51Var, f62 f62Var, byte b) {
        this.a = b;
        this.b = a51Var;
        this.c = f62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a51 a51Var = this.b;
        switch (b) {
            case 0:
                a51Var.onError(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new e62("No provider data returned", (byte) 2);
                }
                a51Var.onError(obj);
                break;
            default:
                a51Var.onError(obj);
                break;
        }
    }
}
