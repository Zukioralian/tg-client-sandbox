package org.telegram.ui.Opexgram;

public final /* synthetic */ class n51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ n51(q51 q51Var, Throwable th, byte b) {
        this.a = b;
        this.b = q51Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = q51Var.f;
                if (a51Var != null) {
                    a51Var.onError(new n41(new o0((byte) 26), th.getMessage()));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var2 = q51Var.f;
                if (a51Var2 != null) {
                    a51Var2.onError(new t31(th.getMessage(), (byte) 2));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
        }
    }
}
