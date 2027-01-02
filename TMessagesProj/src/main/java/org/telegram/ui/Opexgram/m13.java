package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class m13 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LoginActivity.LoginActivityEmailCodeView b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ m13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = loginActivityEmailCodeView;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView = this.b;
        switch (b) {
            case 0:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$22(tL_error, str, tLObject);
                break;
            default:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$20(tL_error, tLObject, str);
                break;
        }
    }

    public /* synthetic */ m13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = loginActivityEmailCodeView;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
