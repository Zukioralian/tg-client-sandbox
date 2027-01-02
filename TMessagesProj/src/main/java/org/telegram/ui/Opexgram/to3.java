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
import org.telegram.tlgen.*;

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
                ((MessagesController) obj2).opex_lambda$processUpdateArray$417((TLGen_Update_updateLangPack) obj);
                break;
            case 2:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$418((TLGen_Update_updateLangPackTooLong) obj);
                break;
            case 3:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$406((TLGen_Update_updateGroupCallMessage) obj);
                break;
            case 4:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$407((TLGen_Update_updateDeleteGroupCallMessages) obj);
                break;
            case 5:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$408((TLGen_Update_updateUserTyping) obj);
                break;
            case 6:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$409((TLGen_Update_updateChatUserTyping) obj);
                break;
            case 7:
                ((MessagesController) obj2).opex_lambda$checkChatInviter$389((TLGen_channels_ChannelParticipant) obj);
                break;
            case 8:
                ((MessagesController) obj2).opex_lambda$checkPromoInfoInternal$177((TLGen_help_PromoData_promoData) obj);
                break;
            case 9:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$436((TLGen_Update_updateChannel) obj);
                break;
            case 10:
                ((MessagesController) obj2).opex_lambda$changeChatAvatar$335((Runnable) obj);
                break;
            case 11:
                ((MessagesController) obj2).opex_lambda$getChannelDifference$356((TLGen_updates_ChannelDifference) obj);
                break;
            case 12:
                ((MessagesController) obj2).opex_lambda$loadAppConfig$38((TLGen_help_AppConfig_appConfig) obj);
                break;
            case 13:
                ((MessagesController) obj2).opex_lambda$checkTosUpdate$173((TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdate) obj);
                break;
            case 14:
                ((MessagesController) obj2).opex_lambda$getSendAsPeers$465((TLGen_channels_SendAsPeers) obj);
                break;
            case 15:
                ((MessagesController) obj2).opex_lambda$createChat$274((TLGen_Updates) obj);
                break;
            case 16:
                ((MessagesController) obj2).opex_lambda$getSponsoredMessages$462((TLGen_messages_SponsoredMessages) obj);
                break;
            case 17:
                MessagesController.opex_lambda$addUserToChat$314((Utilities.Callback) obj2, (Runnable) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) obj2).opex_lambda$createChat$271((TLGen_messages_InvitedUsers) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesController) obj2).opex_lambda$updateConfig$47((TLGen_Config) obj);
                break;
            case 20:
                ((MessagesController) obj2).opex_lambda$requestContactToken$499((Utilities.Callback) obj);
                break;
            case 21:
                MessagesController.opex_lambda$addUsersToChat$309((n01) obj2, (TLGen_User) obj);
                break;
            case 22:
                MessagesController.opex_lambda$performLogout$340((ConnectionsManager) obj2, (TLMethod_auth_logOut) obj);
                break;
            case 23:
                ((MessagesController) obj2).opex_lambda$getDifference$369((TLGen_updates_Difference) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessagesController) obj2).opex_lambda$addToViewsQueue$244((MessageObject) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                MessagesController.SavedMusicIds savedMusicIds = (MessagesController.SavedMusicIds) obj2;
                savedMusicIds.loading = false;
                savedMusicIds.loaded = true;
                if (obj instanceof TLGen_account_SavedMusicIds_savedMusicIds) {
                    savedMusicIds.ids.addAll(((TLGen_account_SavedMusicIds_savedMusicIds) obj).ids);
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
                ((MessagesStorage) obj2).opex_lambda$updateChatParticipants$142((TLGen_ChatParticipants) obj);
                break;
            default:
                ((MessagesStorage) obj2).opex_lambda$updateMessageStateAndIdInternal$233((TLGen_Updates_updates) obj);
                break;
        }
    }
}
