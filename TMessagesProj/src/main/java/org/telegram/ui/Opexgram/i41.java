package org.telegram.ui.Opexgram;

public final /* synthetic */ class i41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ u31 c;

    public /* synthetic */ i41(m41 m41Var, u31 u31Var, byte b) {
        this.a = b;
        this.b = m41Var;
        this.c = u31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = m41Var.f;
                if (a51Var != null) {
                    a51Var.onError(obj);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var2 = m41Var.f;
                if (a51Var2 == null) {
                    em2.c("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new t31("No provider data returned", (byte) 2);
                }
                a51Var2.onError(obj);
                return;
        }
    }
}
