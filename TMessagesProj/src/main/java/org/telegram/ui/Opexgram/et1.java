package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.MessagesStorage;

/* loaded from: classes.dex */
public final /* synthetic */ class et1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;

    public /* synthetic */ et1(MessagesStorage messagesStorage, byte b) {
        this.a = b;
        this.b = messagesStorage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                FactCheckController.lambda$clearExpiredInDatabase$7(messagesStorage);
                break;
            case 1:
                messagesStorage.lambda$updateFiltersReadCounter$139();
                break;
            case 2:
                messagesStorage.lambda$new$0();
                break;
            case 3:
                messagesStorage.lambda$reset$78();
                break;
            case 4:
                messagesStorage.buildDeferredIndexes();
                break;
            case 5:
                messagesStorage.lambda$updateMutedDialogsFiltersCounters$42();
                break;
            case 6:
                messagesStorage.lambda$clearSentMedia$184();
                break;
            case 7:
                messagesStorage.lambda$broadcastQuickRepliesMessagesChange$244();
                break;
            case 8:
                messagesStorage.lambda$deleteAllStoryPushMessages$46();
                break;
            case 9:
                messagesStorage.lambda$fixNotificationSettings$15();
                break;
            case 10:
                messagesStorage.lambda$deleteAllStoryReactionPushMessages$47();
                break;
            case 11:
                messagesStorage.lambda$fullReset$80();
                break;
            case 12:
                messagesStorage.lambda$debugShowMigrationHint$7();
                break;
            case 13:
                messagesStorage.lambda$getContacts$172();
                break;
            case 14:
                messagesStorage.lambda$onDatabaseMigrationEnabled$3();
                break;
            case 15:
                messagesStorage.lambda$saveDialogFilter$90();
                break;
            case 16:
                messagesStorage.lambda$clearLocalDatabase$61();
                break;
            case 17:
                messagesStorage.lambda$clearLocalDatabase$60();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                messagesStorage.lambda$fullReset$79();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                messagesStorage.lambda$clearWidgetHeights$59();
                break;
            case 20:
                messagesStorage.lambda$loadUnreadMessages$94();
                break;
            case 21:
                messagesStorage.lambda$openDatabase$1();
                break;
            case 22:
                messagesStorage.lambda$openDatabase$2();
                break;
            case 23:
                messagesStorage.lambda$checkSQLException$14();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                messagesStorage.lambda$resetAllUnreadCounters$273();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                messagesStorage.lambda$updateDbToLastVersion$9();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                messagesStorage.lambda$updateDbToLastVersion$10();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                messagesStorage.lambda$loadDialogFilters$84();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                messagesStorage.lambda$getWallpapers$98();
                break;
            default:
                messagesStorage.lambda$loadPendingTasks$39();
                break;
        }
    }
}
