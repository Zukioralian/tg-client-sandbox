package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.LoginActivity;

public final class f23 implements AlertDialog.OnButtonClickListener {
    public final byte a;
    public final LoginActivity.LoginActivityRecoverView b;

    public f23(LoginActivity.LoginActivityRecoverView loginActivityRecoverView, byte b) {
        this.a = b;
        this.b = loginActivityRecoverView;
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 0:
                this.b.opex_lambda$new$2(alertDialog, i);
                break;
            default:
                this.b.opex_lambda$new$3(alertDialog, i);
                break;
        }
    }
}
