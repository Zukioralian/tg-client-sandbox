package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class rl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ rl(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.startFireworks();
                break;
            case 1:
                chatActivity.lambda$openSearchWithText$413("");
                break;
            case 2:
                chatActivity.checkSavedMessagesHint();
                break;
            case 3:
                chatActivity.checkConversionDateTimeToast();
                break;
            case 4:
                chatActivity.lambda$applyDraftMaybe$282();
                break;
            case 5:
                chatActivity.lambda$createTopicsTabs$108();
                break;
            case 6:
                chatActivity.lambda$createTopicsTabs$109();
                break;
            case 7:
                chatActivity.lambda$createView$81();
                break;
            case 8:
                chatActivity.lambda$showPinnedProgress$194();
                break;
            case 9:
                chatActivity.lambda$updateSelectedMessageReactions$197();
                break;
            case 10:
                chatActivity.inlineUpdate1();
                break;
            case 11:
                chatActivity.lambda$showGigagroupConvertAlert$235();
                break;
            case 12:
                chatActivity.lambda$startMessageUnselect$191();
                break;
            case 13:
                chatActivity.inlineUpdate2();
                break;
            case 14:
                chatActivity.lambda$didReceivedNotification_messagesDidLoad$202();
                break;
            case 15:
                chatActivity.lambda$didReceivedNotification_messagesDidLoad$203();
                break;
            case 16:
                chatActivity.lambda$didReceivedNotification_messagesDidLoad$205();
                break;
            case 17:
                chatActivity.lambda$createView$29();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                chatActivity.lambda$didReceivedNotification5$215();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                chatActivity.lambda$didReceivedNotification5$217();
                break;
            case 20:
                chatActivity.lambda$checkGroupEmojiPackHint$242();
                break;
            case 21:
                chatActivity.lambda$didReceivedNotification5$218();
                break;
            case 22:
                chatActivity.checkSavedMessagesTagHint();
                break;
            case 23:
                chatActivity.lambda$onEditTextDialogClose$146();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                chatActivity.lambda$scrollToMessageId$192();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                chatActivity.showChecksHint();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                chatActivity.lambda$firstLoadMessages$19();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                chatActivity.lambda$showFieldPanel$170();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                chatActivity.lambda$onResume$279();
                break;
            default:
                chatActivity.lambda$showFieldPanel$171();
                break;
        }
    }
}
