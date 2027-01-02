package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class x13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityPasswordView b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ x13(LoginActivity.LoginActivityPasswordView loginActivityPasswordView, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = loginActivityPasswordView;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        LoginActivity.LoginActivityPasswordView loginActivityPasswordView = this.b;
        switch (b) {
            case 0:
                loginActivityPasswordView.opex_lambda$onNextPressed$7(tL_error, tLObject);
                break;
            case 1:
                loginActivityPasswordView.opex_lambda$new$3(tL_error, tLObject);
                break;
            default:
                loginActivityPasswordView.opex_lambda$onNextPressed$10(tL_error, tLObject);
                break;
        }
    }
}
