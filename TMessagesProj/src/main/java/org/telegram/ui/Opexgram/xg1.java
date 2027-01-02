package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.DialogsActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class xg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DialogsActivity b;

    public /* synthetic */ xg1(DialogsActivity dialogsActivity, byte b) {
        this.a = b;
        this.b = dialogsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        DialogsActivity dialogsActivity = this.b;
        switch (b) {
            case 0:
                dialogsActivity.opex_lambda$updateDialogsHint$55();
                break;
            case 1:
                dialogsActivity.opex_lambda$updateDialogsHint$45();
                break;
            case 2:
                dialogsActivity.opex_lambda$showArchiveHelp$93();
                break;
            case 3:
                dialogsActivity.opex_lambda$showFiltersHint$134();
                break;
            case 4:
                dialogsActivity.opex_lambda$showItemOptions$174();
                break;
            case 5:
                dialogsActivity.opex_lambda$pinDialog$125();
                break;
            case 6:
                dialogsActivity.opex_lambda$onGetDebugItems$156();
                break;
            case 7:
                dialogsActivity.opex_lambda$onGetDebugItems$157();
                break;
            case 8:
                dialogsActivity.opex_lambda$setStoriesOvercroll$33();
                break;
            case 9:
                dialogsActivity.opex_lambda$showPremiumBlockedToast$37();
                break;
            case 10:
                dialogsActivity.opex_lambda$createView$29();
                break;
            case 11:
                dialogsActivity.opex_lambda$createView$30();
                break;
            case 12:
                dialogsActivity.opex_lambda$createView$9();
                break;
            case 13:
                dialogsActivity.opex_lambda$createView$13();
                break;
            case 14:
                dialogsActivity.checkInsets();
                break;
            case 15:
                dialogsActivity.listViewTick();
                break;
            case 16:
                dialogsActivity.opex_lambda$new$113();
                break;
            case 17:
                dialogsActivity.opex_lambda$onRequestPermissionsResultFragment$129();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                dialogsActivity.createSearchViewPager();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                dialogsActivity.opex_lambda$updateDialogsHint$45();
                break;
            default:
                dialogsActivity.updateSelectedCount();
                break;
        }
    }
}
