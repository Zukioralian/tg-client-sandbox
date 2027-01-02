package org.telegram.ui.Opexgram;

import android.content.Context;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.ui.ActionBar.AlertDialog;

/* loaded from: classes.dex */
public final /* synthetic */ class am5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SecretChatHelper b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ AlertDialog d;

    public /* synthetic */ am5(SecretChatHelper secretChatHelper, Context context, AlertDialog alertDialog, byte b) {
        this.a = b;
        this.b = secretChatHelper;
        this.c = context;
        this.d = alertDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AlertDialog alertDialog = this.d;
        Context context = this.c;
        SecretChatHelper secretChatHelper = this.b;
        switch (b) {
            case 0:
                secretChatHelper.opex_lambda$startSecretChat$29(context, alertDialog);
                break;
            default:
                secretChatHelper.opex_lambda$startSecretChat$27(context, alertDialog);
                break;
        }
    }
}
