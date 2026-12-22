package org.telegram.ui.Opexgram;
import org.json.JSONException;

public final /* synthetic */ class m51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q51 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ m51(q51 q51Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = q51Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                a51 a51Var = q51Var.f;
                if (a51Var != null) {
                    a51Var.onError(new n41(new o0((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                a51 a51Var2 = q51Var.f;
                if (a51Var2 == null) {
                    em2.c("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                a51Var2.onError((message == null || message.length() <= 0) ? new n41(new o0((byte) 4), "Unknown error") : new n41(new o0((byte) 4), message));
                return;
        }
    }
}
