package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ChatMessagesMetadataController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.Timer;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.broadcast.BroadcastNetwork;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_invitedUsers;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStorage;

public final /* synthetic */ class g40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g40(MediaDataController mediaDataController, Timer.Task task, long j, ArrayList arrayList) {
        this.a = (byte) 9;
        this.c = mediaDataController;
        this.e = task;
        this.b = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((BroadcastNetwork) obj3).opex_lambda$requestLiveEdge$1((ArrayList) obj2, (BroadcastController.LiveEdgeCallback) obj, j);
                break;
            case 1:
                CameraController.i((CameraController) obj3, (File) obj2, (Bitmap) obj, j);
                break;
            case 2:
                ChatAttachAlert.C0((ChatAttachAlert) obj3, j, (ChatActivity) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 3:
                ((ChatMessagesMetadataController) obj3).opex_lambda$loadStoriesForMessages$1((MessageObject) obj2, j, (TL_stories.StoryItem) obj);
                break;
            case 4:
                DialogsActivity.l2((DialogsActivity) obj3, (MessagesController.DialogFilter) obj2, (TLRPC.Dialog) obj, j);
                break;
            case 5:
                GramWallet.u0((GramWallet) obj3, (TL_wallet.encryptedSecretPhrasePart[]) obj2, j, (w) obj);
                break;
            case 6:
                GramWalletStorage.c((GramWalletStorage) obj3, (Utilities.Callback) obj2, j, (String) obj);
                break;
            case 7:
                Utilities.Callback callback = (Utilities.Callback) obj;
                GramWalletStorage.e(j, callback, (GramWallet.SecretPhrase) obj2, (GramWalletStorage) obj3);
                break;
            case 8:
                GroupCallActivity.S0((GroupCallActivity) obj3, j, (AlertDialog[]) obj2, (TLRPC.User) obj);
                break;
            case 9:
                ((MediaDataController) obj3).opex_lambda$loadReplyMessagesForMessages$170((Timer.Task) obj, j, (ArrayList) obj2);
                break;
            case 10:
                ((MessagesController) obj3).opex_lambda$checkChatInviter$392(j, (ArrayList) obj2, (TLRPC.TL_channels_channelParticipant) obj);
                break;
            case 11:
                ((MessagesController) obj3).opex_lambda$addUserToChat$315((Utilities.Callback) obj2, (TLRPC.TL_messages_invitedUsers) obj, j);
                break;
            case 12:
                ((MessagesController) obj3).opex_lambda$updateChannelUserName$305(j, (String) obj2, (Runnable) obj);
                break;
            case 13:
                ((MessagesController) obj3).opex_lambda$checkPromoInfoInternal$178((TLRPC.TL_help_promoData) obj2, (TLRPC.TL_messages_peerDialogs) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((MessagesController) obj3).opex_lambda$reloadMessages$80(j, (ArrayList) obj2, (ArrayList) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((MessagesStorage) obj3).opex_lambda$loadPendingTasks$20((TLRPC.TL_dialog) obj2, (TLRPC.InputPeer) obj, j);
                break;
            case 16:
                ((MessagesStorage) obj3).opex_lambda$onReactionsUpdate$124((TLRPC.TL_messageReactions) obj2, (TLRPC.TL_messageReactions) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((MessagesStorage) obj3).opex_lambda$getUserSync$281((TLRPC.User[]) obj2, j, (CountDownLatch) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesStorage) obj3).opex_lambda$deleteUserChatHistory$102((ArrayList) obj2, j, (ArrayList) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesStorage) obj3).opex_lambda$containsLocalDialog$200(j, (Boolean[]) obj2, (CountDownLatch) obj);
                break;
            case 20:
                ((MessagesStorage) obj3).opex_lambda$getChannelPtsSync$280(j, (Integer[]) obj2, (CountDownLatch) obj);
                break;
            case 21:
                ((MessagesStorage) obj3).opex_lambda$getChatSync$282((TLRPC.Chat[]) obj2, j, (CountDownLatch) obj);
                break;
            case 22:
                ((MessagesStorage) obj3).opex_lambda$getEncryptedChat$198(j, (ArrayList) obj2, (CountDownLatch) obj);
                break;
            case 23:
                ((MessagesStorage) obj3).opex_lambda$updateMessagePollResults$118(j, (TLRPC.Poll) obj2, (TLRPC.PollResults) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((od4) obj3).h(j, (TLObject) obj, (TLRPC.TL_error) obj2);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PhotoViewer.u((PhotoViewer) obj3, (String) obj2, (MediaController.PhotoEntry) obj, j);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                QuickRepliesController.f((QuickRepliesController) obj3, (MessagesStorage) obj2, j, (Runnable) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                QuickRepliesController.a((QuickRepliesController) obj3, (MessagesStorage) obj2, (QuickRepliesController.QuickReply) obj, j);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((SavedMessagesController) obj3).opex_lambda$updateDialogsLastMessage$9((MessagesStorage) obj, (ArrayList) obj2, j);
                break;
            default:
                ((SavedMessagesController) obj3).opex_lambda$loadCache$7((MessagesStorage) obj2, j, (Runnable) obj);
                break;
        }
    }

    public /* synthetic */ g40(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ g40(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ g40(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ g40(SavedMessagesController savedMessagesController, MessagesStorage messagesStorage, ArrayList arrayList, long j) {
        this.a = (byte) 28;
        this.c = savedMessagesController;
        this.e = messagesStorage;
        this.d = arrayList;
        this.b = j;
    }
}
