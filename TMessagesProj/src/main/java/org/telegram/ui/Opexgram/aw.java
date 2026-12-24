package org.telegram.ui.Opexgram;

import org.telegram.messenger.BillingController;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.SharedMediaLayout;

/* loaded from: classes3.dex */
public final /* synthetic */ class aw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AlertDialog[] b;

    public /* synthetic */ aw(AlertDialog[] alertDialogArr, byte b) {
        this.a = b;
        this.b = alertDialogArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AlertDialog[] alertDialogArr = this.b;
        switch (b) {
            case 0:
                BillingController.lambda$onPurchasesUpdatedInternal$5(alertDialogArr);
                break;
            case 1:
                BillingController.lambda$onPurchasesUpdatedInternal$6(alertDialogArr);
                break;
            case 2:
                ChatActivity.lambda$processSelectedOption$382(alertDialogArr);
                break;
            case 3:
                ChatActivity.lambda$processSelectedOption$387(alertDialogArr);
                break;
            case 4:
                ChatRightsEditActivity.lambda$setGuardBotImpl$10(alertDialogArr);
                break;
            case 5:
                ChatRightsEditActivity.lambda$setGuardBotImpl$12(alertDialogArr);
                break;
            case 6:
                ChatRightsEditActivity.lambda$setGuardBotImpl$9(alertDialogArr);
                break;
            case 7:
                ChatRightsEditActivity.lambda$setGuardBotImpl$11(alertDialogArr);
                break;
            case 8:
                DialogsBotsAdapter.lambda$new$1(alertDialogArr);
                break;
            case 9:
                SharedMediaLayout.lambda$new$18(alertDialogArr);
                break;
            default:
                SharedMediaLayout.lambda$new$14(alertDialogArr);
                break;
        }
    }
}
