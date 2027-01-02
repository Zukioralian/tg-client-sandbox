package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.PassportActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class xs4 implements AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PassportActivity.PhoneConfirmationView b;

    public /* synthetic */ xs4(PassportActivity.PhoneConfirmationView phoneConfirmationView, byte b) {
        this.a = b;
        this.b = phoneConfirmationView;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        PassportActivity.PhoneConfirmationView phoneConfirmationView = this.b;
        switch (b) {
            case 0:
                phoneConfirmationView.opex_lambda$resendCode$1(alertDialog, i);
                break;
            default:
                phoneConfirmationView.opex_lambda$onBackPressed$8(alertDialog, i);
                break;
        }
    }
}
