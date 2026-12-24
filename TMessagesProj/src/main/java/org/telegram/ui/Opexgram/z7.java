package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes3.dex */
public final /* synthetic */ class z7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AlertDialog b;

    public /* synthetic */ z7(AlertDialog alertDialog, byte b) {
        this.a = b;
        this.b = alertDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AlertDialog alertDialog = this.b;
        switch (b) {
            case 0:
                alertDialog.dismiss();
                break;
            case 1:
                AlertDialog.h(alertDialog);
                break;
            case 2:
                AlertDialog.j(alertDialog);
                break;
            case 3:
                AlertDialog.p(alertDialog);
                break;
            case 4:
                AlertDialog.l(alertDialog);
                break;
            case 5:
                AlertsCreator.t(alertDialog);
                break;
            case 6:
                MediaController.V(alertDialog);
                break;
            default:
                StarGiftSheet.e1(alertDialog);
                break;
        }
    }
}
