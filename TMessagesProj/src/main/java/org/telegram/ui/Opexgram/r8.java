package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;

public final /* synthetic */ class r8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AlertDialog b;
    public final /* synthetic */ Context c;

    public /* synthetic */ r8(Context context, AlertDialog alertDialog, byte b) {
        this.a = b;
        this.c = context;
        this.b = alertDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AlertDialog alertDialog = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                AlertsCreator.Z0(context, alertDialog);
                break;
            case 1:
                AlertsCreator.Q0(context, alertDialog);
                break;
            case 2:
                MessagesController.opex_lambda$convertToMegaGroup$276(context, alertDialog);
                break;
            case 3:
                MessagesController.opex_lambda$convertToGigaGroup$281(context, alertDialog);
                break;
            default:
                SecretChatHelper.opex_lambda$startSecretChat$24(context, alertDialog);
                break;
        }
    }

    public /* synthetic */ r8(AlertDialog alertDialog, Context context, byte b) {
        this.a = b;
        this.b = alertDialog;
        this.c = context;
    }
}
