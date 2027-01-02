package org.telegram.ui.Opexgram;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class l13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityEmailCodeView b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLMethod_auth_resetLoginEmail d;

    public /* synthetic */ l13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, Bundle bundle, TLMethod_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = loginActivityEmailCodeView;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
        Bundle bundle = this.c;
        LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView = this.b;
        switch (b) {
            case 0:
                loginActivityEmailCodeView.opex_lambda$requestEmailReset$13(bundle, tL_auth_resetLoginEmail, tLObject, tL_error);
                break;
            default:
                loginActivityEmailCodeView.opex_lambda$new$5(bundle, tL_auth_resetLoginEmail, tLObject, tL_error);
                break;
        }
    }
}
