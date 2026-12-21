package org.telegram.ui.Opexgram;

public final /* synthetic */ class p51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;
    public final /* synthetic */ u31 c;

    public /* synthetic */ p51(q51 q51Var, u31 u31Var, byte b) {
        this.a = b;
        this.b = q51Var;
        this.c = u31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u31 u31Var = this.c;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = q51Var.f;
                if (a51Var != null) {
                    a51Var.onError(u31Var);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            case 1:
                a51 a51Var2 = q51Var.f;
                if (a51Var2 != null) {
                    a51Var2.onError(u31Var);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var3 = q51Var.f;
                if (a51Var3 != null) {
                    a51Var3.onError(u31Var);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
        }
    }
}
