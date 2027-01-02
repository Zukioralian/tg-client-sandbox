package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class nf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ nf0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$didReceivedNotification4$209();
                break;
            case 1:
                chatActivity.opex_lambda$updateMessagesVisiblePart$179();
                break;
            case 2:
                chatActivity.opex_lambda$didReceivedNotification6$221();
                break;
            case 3:
                chatActivity.opex_lambda$updateTopPanel$270();
                break;
            case 4:
                chatActivity.opex_lambda$updateTopPanel$271();
                break;
            case 5:
                chatActivity.opex_lambda$onPause$280();
                break;
            case 6:
                chatActivity.opex_lambda$createView$72();
                break;
            case 7:
                chatActivity.opex_lambda$createView$69();
                break;
            case 8:
                chatActivity.opex_lambda$updateBottomOverlay$254();
                break;
            case 9:
                chatActivity.opex_lambda$onSideControlButtonOnLongClick$528();
                break;
            case 10:
                chatActivity.opex_lambda$onSideControlButtonOnLongClick$529();
                break;
            case 11:
                chatActivity.opex_lambda$onSideControlButtonOnLongClick$530();
                break;
            case 12:
                chatActivity.opex_lambda$showChannelMembershipMenu$185();
                break;
            case 13:
                chatActivity.opex_lambda$showChannelMembershipMenu$186();
                break;
            case 14:
                chatActivity.opex_lambda$showChannelMembershipMenu$188();
                break;
            case 15:
                chatActivity.opex_lambda$checkSecretMessageForLocation$232();
                break;
            case 16:
                chatActivity.opex_lambda$updateBottomOverlay$257();
                break;
            case 17:
                chatActivity.opex_lambda$checkThemeEmoticonOrWallpaper$444();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                chatActivity.checkInsets();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                chatActivity.opex_lambda$checkListViewPaddings$277();
                break;
            case 20:
                chatActivity.opex_lambda$new$0();
                break;
            case 21:
                chatActivity.opex_lambda$forwardMessages$169();
                break;
            case 22:
                chatActivity.opex_lambda$sendMedia$417();
                break;
            case 23:
                chatActivity.opex_lambda$new$7();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                chatActivity.opex_lambda$createDeleteMessagesAlert$283();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                chatActivity.opex_lambda$createDeleteMessagesAlert$284();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                chatActivity.opex_lambda$new$8();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                chatActivity.opex_lambda$didSelectDialogs$406();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                chatActivity.opex_lambda$didReceivedNotification_messagesDidLoad$204();
                break;
            default:
                chatActivity.opex_lambda$new$9();
                break;
        }
    }
}
