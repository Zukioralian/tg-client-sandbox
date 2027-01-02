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
                BillingController.opex_lambda$onPurchasesUpdatedInternal$5(alertDialogArr);
                break;
            case 1:
                BillingController.opex_lambda$onPurchasesUpdatedInternal$6(alertDialogArr);
                break;
            case 2:
                ChatActivity.opex_lambda$processSelectedOption$382(alertDialogArr);
                break;
            case 3:
                ChatActivity.opex_lambda$processSelectedOption$387(alertDialogArr);
                break;
            case 4:
                ChatRightsEditActivity.opex_lambda$setGuardBotImpl$10(alertDialogArr);
                break;
            case 5:
                ChatRightsEditActivity.opex_lambda$setGuardBotImpl$12(alertDialogArr);
                break;
            case 6:
                ChatRightsEditActivity.opex_lambda$setGuardBotImpl$9(alertDialogArr);
                break;
            case 7:
                ChatRightsEditActivity.opex_lambda$setGuardBotImpl$11(alertDialogArr);
                break;
            case 8:
                DialogsBotsAdapter.opex_lambda$new$1(alertDialogArr);
                break;
            case 9:
                SharedMediaLayout.opex_lambda$new$18(alertDialogArr);
                break;
            default:
                SharedMediaLayout.opex_lambda$new$14(alertDialogArr);
                break;
        }
    }
}
