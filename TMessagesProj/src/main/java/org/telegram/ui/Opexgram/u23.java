package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class u23 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivitySmsView b;

    public /* synthetic */ u23(LoginActivity.LoginActivitySmsView loginActivitySmsView, byte b) {
        this.a = b;
        this.b = loginActivitySmsView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LoginActivity.LoginActivitySmsView loginActivitySmsView = this.b;
        switch (b) {
            case 0:
                loginActivitySmsView.opex_lambda$onNextPressed$26(dialogInterface);
                break;
            default:
                loginActivitySmsView.opex_lambda$onNextPressed$22(dialogInterface);
                break;
        }
    }
}
