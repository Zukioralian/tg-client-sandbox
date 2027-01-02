package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class s13 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ LoginActivity.LoginActivityNewPasswordView b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ s13(LoginActivity.LoginActivityNewPasswordView loginActivityNewPasswordView, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = loginActivityNewPasswordView;
        this.c = tL_error;
        this.d = str;
        this.e = str2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.f;
        String str = this.e;
        String str2 = this.d;
        TLRPC.TL_error tL_error = this.c;
        LoginActivity.LoginActivityNewPasswordView loginActivityNewPasswordView = this.b;
        switch (b) {
            case 0:
                loginActivityNewPasswordView.opex_lambda$recoverPassword$4(tL_error, tLObject, str2, str);
                break;
            default:
                loginActivityNewPasswordView.opex_lambda$recoverPassword$7(tL_error, str2, str, tLObject);
                break;
        }
    }

    public /* synthetic */ s13(LoginActivity.LoginActivityNewPasswordView loginActivityNewPasswordView, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = loginActivityNewPasswordView;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
