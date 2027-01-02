package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class w13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityPasswordView b;

    public /* synthetic */ w13(LoginActivity.LoginActivityPasswordView loginActivityPasswordView, byte b) {
        this.a = b;
        this.b = loginActivityPasswordView;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LoginActivity.LoginActivityPasswordView loginActivityPasswordView = this.b;
        switch (b) {
            case 0:
                loginActivityPasswordView.opex_lambda$onNextPressed$8(tLObject, tL_error);
                break;
            case 1:
                loginActivityPasswordView.opex_lambda$new$4(tLObject, tL_error);
                break;
            default:
                loginActivityPasswordView.opex_lambda$onNextPressed$11(tLObject, tL_error);
                break;
        }
    }
}
