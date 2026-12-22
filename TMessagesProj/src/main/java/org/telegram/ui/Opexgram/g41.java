package org.telegram.ui.Opexgram;

public final /* synthetic */ class g41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m41 b;

    public /* synthetic */ g41(m41 m41Var, byte b) {
        this.a = b;
        this.b = m41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = m41Var.f;
                if (a51Var != null) {
                    a51Var.onError(new t31("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var2 = m41Var.f;
                if (a51Var2 != null) {
                    a51Var2.onError(new t31("No provider data returned.", (byte) 2));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
        }
    }
}
