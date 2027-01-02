package org.telegram.ui.Opexgram;

import android.os.Bundle;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class q13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivityEmailCodeView b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ q13(LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView, Bundle bundle, byte b) {
        this.a = b;
        this.b = loginActivityEmailCodeView;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Bundle bundle = this.c;
        LoginActivity.LoginActivityEmailCodeView loginActivityEmailCodeView = this.b;
        switch (b) {
            case 0:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$17(bundle);
                break;
            default:
                loginActivityEmailCodeView.opex_lambda$onNextPressed$19(bundle);
                break;
        }
    }
}
