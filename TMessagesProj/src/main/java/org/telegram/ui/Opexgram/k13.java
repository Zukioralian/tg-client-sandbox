package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class k13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityEmailCodeView b;
    public final /* synthetic */ String c;

    public /* synthetic */ k13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, String str, byte b) {
        this.a = b;
        this.b = loginActivityEmailCodeView;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView = this.b;
        switch (b) {
            case 0:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$23(str, tLObject, tL_error);
                break;
            default:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$21(str, tLObject, tL_error);
                break;
        }
    }
}
