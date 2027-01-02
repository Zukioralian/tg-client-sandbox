package org.telegram.ui.Opexgram;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.LoginActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class p13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityEmailCodeView b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLRPC.TL_error e;
    public final /* synthetic */ TLMethod_auth_resetLoginEmail f;

    public /* synthetic */ p13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = loginActivityEmailCodeView;
        this.c = tLObject;
        this.d = bundle;
        this.e = tL_error;
        this.f = tL_auth_resetLoginEmail;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLMethod_auth_resetLoginEmail tL_auth_resetLoginEmail = this.f;
        TLRPC.TL_error tL_error = this.e;
        Bundle bundle = this.d;
        TLObject tLObject = this.c;
        LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView = this.b;
        switch (b) {
            case 0:
                loginActivityEmailCodeView.opex_lambda$requestEmailReset$12(tLObject, bundle, tL_error, tL_auth_resetLoginEmail);
                break;
            default:
                loginActivityEmailCodeView.opex_lambda$new$4(tLObject, bundle, tL_error, tL_auth_resetLoginEmail);
                break;
        }
    }
}
