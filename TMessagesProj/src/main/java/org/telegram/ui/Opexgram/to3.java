package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;

/* loaded from: classes.dex */
public final /* synthetic */ class to3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ to3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$415((TLRPC.Message) obj);
                break;
            case 1:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$417((TL_update.TL_updateLangPack) obj);
                break;
            case 2:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$418((TL_update.TL_updateLangPackTooLong) obj);
                break;
            case 3:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$406((TL_update.TL_updateGroupCallMessage) obj);
                break;
            case 4:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$407((TL_update.TL_updateDeleteGroupCallMessages) obj);
                break;
            case 5:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$408((TL_update.TL_updateUserTyping) obj);
                break;
            case 6:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$409((TL_update.TL_updateChatUserTyping) obj);
                break;
            case 7:
                ((MessagesController) obj2).opex_lambda$checkChatInviter$389((TLRPC.TL_channels_channelParticipant) obj);
                break;
            case 8:
                ((MessagesController) obj2).opex_lambda$checkPromoInfoInternal$177((TLRPC.TL_help_promoData) obj);
                break;
            case 9:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$436((TL_update.TL_updateChannel) obj);
                break;
            case 10:
                ((MessagesController) obj2).opex_lambda$changeChatAvatar$335((Runnable) obj);
                break;
            case 11:
                ((MessagesController) obj2).opex_lambda$getChannelDifference$356((TLRPC.updates_ChannelDifference) obj);
                break;
            case 12:
                ((MessagesController) obj2).opex_lambda$loadAppConfig$38((TLRPC.TL_help_appConfig) obj);
                break;
            case 13:
                ((MessagesController) obj2).opex_lambda$checkTosUpdate$173((TLRPC.TL_help_termsOfServiceUpdate) obj);
                break;
            case 14:
                ((MessagesController) obj2).opex_lambda$getSendAsPeers$465((TLRPC.TL_channels_sendAsPeers) obj);
                break;
            case 15:
                ((MessagesController) obj2).opex_lambda$createChat$274((TLRPC.Updates) obj);
                break;
            case 16:
                ((MessagesController) obj2).opex_lambda$getSponsoredMessages$462((TLRPC.messages_SponsoredMessages) obj);
                break;
            case 17:
                MessagesController.opex_lambda$addUserToChat$314((Utilities.Callback) obj2, (Runnable) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) obj2).opex_lambda$createChat$271((TLRPC.TL_messages_invitedUsers) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesController) obj2).opex_lambda$updateConfig$47((TLRPC.TL_config) obj);
                break;
            case 20:
                ((MessagesController) obj2).opex_lambda$requestContactToken$499((Utilities.Callback) obj);
                break;
            case 21:
                MessagesController.opex_lambda$addUsersToChat$309((n01) obj2, (TLRPC.User) obj);
                break;
            case 22:
                MessagesController.opex_lambda$performLogout$340((ConnectionsManager) obj2, (TLRPC.TL_auth_logOut) obj);
                break;
            case 23:
                ((MessagesController) obj2).opex_lambda$getDifference$369((TLRPC.updates_Difference) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessagesController) obj2).opex_lambda$addToViewsQueue$244((MessageObject) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                MessagesController.SavedMusicIds savedMusicIds = (MessagesController.SavedMusicIds) obj2;
                savedMusicIds.loading = false;
                savedMusicIds.loaded = true;
                if (obj instanceof TL_account.TL_savedMusicIds) {
                    savedMusicIds.ids.addAll(((TL_account.TL_savedMusicIds) obj).ids);
                }
                NotificationCenter.getInstance(savedMusicIds.currentAccount).postNotificationName(NotificationCenter.musicIdsLoaded);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MessagesStorage) obj2).opex_lambda$buildDeferredIndexes$6((SQLiteDatabase) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((MessagesStorage) obj2).opex_lambda$putPushMessage$48((MessageObject) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesStorage) obj2).opex_lambda$updateChatParticipants$142((TLRPC.ChatParticipants) obj);
                break;
            default:
                ((MessagesStorage) obj2).opex_lambda$updateMessageStateAndIdInternal$233((TLRPC.TL_updates) obj);
                break;
        }
    }
}
