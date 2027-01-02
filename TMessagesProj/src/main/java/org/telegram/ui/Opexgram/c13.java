package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class c13 implements AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity b;

    public /* synthetic */ c13(LoginActivity loginActivity, byte b) {
        this.a = b;
        this.b = loginActivity;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        LoginActivity loginActivity = this.b;
        switch (b) {
            case 0:
                loginActivity.opex_lambda$onDoneButtonPressed$13(alertDialog, i);
                break;
            default:
                loginActivity.opex_lambda$resendCodeFromSafetyNet$19(alertDialog, i);
                break;
        }
    }
}
