package org.telegram.ui.Opexgram;

import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class z03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity b;

    public /* synthetic */ z03(LoginActivity loginActivity, byte b) {
        this.a = b;
        this.b = loginActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LoginActivity loginActivity = this.b;
        switch (b) {
            case 0:
                loginActivity.opex_lambda$onDialogDismiss$9();
                break;
            case 1:
                loginActivity.opex_lambda$showProxyButtonDelayed$35();
                break;
            default:
                loginActivity.opex_lambda$resendCodeFromSafetyNet$20();
                break;
        }
    }
}
