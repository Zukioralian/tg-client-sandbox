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
                alertDialog.dismissWindow();
                break;
            case 2:
                alertDialog.startEnterDim();
                break;
            case 3:
                alertDialog.lambda$startExitAnimation$15();
                break;
            case 4:
                alertDialog.lambda$new$0();
                break;
            case 5:
                AlertsCreator.lambda$performAskAQuestion$49(alertDialog);
                break;
            case 6:
                MediaController.lambda$saveFile$45(alertDialog);
                break;
            default:
                StarGiftSheet.lambda$show$129(alertDialog);
                break;
        }
    }
}
