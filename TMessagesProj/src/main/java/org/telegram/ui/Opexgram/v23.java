package org.telegram.ui.Opexgram;

import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class v23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginPayView b;

    public /* synthetic */ v23(LoginActivity.LoginPayView loginPayView, byte b) {
        this.a = b;
        this.b = loginPayView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LoginActivity.LoginPayView loginPayView = this.b;
        switch (b) {
            case 0:
                loginPayView.poll();
                break;
            case 1:
                loginPayView.opex_lambda$new$0();
                break;
            case 2:
                loginPayView.opex_lambda$setParams$9();
                break;
            case 3:
                loginPayView.opex_lambda$setParams$7();
                break;
            default:
                loginPayView.opex_lambda$setParams$20();
                break;
        }
    }
}
