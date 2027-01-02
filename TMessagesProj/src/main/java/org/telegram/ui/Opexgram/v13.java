package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class v13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityNewPasswordView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ v13(LoginActivity.LoginActivityNewPasswordView loginActivityNewPasswordView, String str, String str2, byte b) {
        this.a = b;
        this.b = loginActivityNewPasswordView;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.d;
        String str2 = this.c;
        LoginActivity.LoginActivityNewPasswordView loginActivityNewPasswordView = this.b;
        switch (b) {
            case 0:
                loginActivityNewPasswordView.opex_lambda$recoverPassword$8(str2, str, tLObject, tL_error);
                break;
            default:
                loginActivityNewPasswordView.opex_lambda$recoverPassword$5(str2, str, tLObject, tL_error);
                break;
        }
    }
}
