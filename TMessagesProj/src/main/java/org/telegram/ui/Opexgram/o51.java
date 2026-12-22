package org.telegram.ui.Opexgram;

public final /* synthetic */ class o51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;

    public /* synthetic */ o51(q51 q51Var, byte b) {
        this.a = b;
        this.b = q51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = q51Var.f;
                if (a51Var != null) {
                    a51Var.onError(new t31("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var2 = q51Var.f;
                if (a51Var2 != null) {
                    a51Var2.onError(new n41(new o0((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
        }
    }
}
