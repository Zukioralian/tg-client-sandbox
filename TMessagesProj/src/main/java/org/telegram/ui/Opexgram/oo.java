package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileUploadOperation;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationsSettingsFacade;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_deleteScheduledMessages;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.recorder.StoryCaptions;

public final /* synthetic */ class oo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oo(long j, xa4 xa4Var, ib4 ib4Var, long j2) {
        this.a = (byte) 12;
        this.b = j;
        this.d = xa4Var;
        this.e = ib4Var;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                String str = (String) obj;
                qo qoVar = ((po) obj2).b;
                String str2 = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1008, new bw0(K, str, this.c, this.b));
                break;
            case 1:
                ChatNotificationsPopupWrapper.l((ChatNotificationsPopupWrapper) obj2, this.b, this.c, (HashSet) obj);
                break;
            case 2:
                ((FileUploadOperation) obj2).opex_lambda$checkNewDataAvailable$4((Float) obj, this.b, this.c);
                break;
            case 3:
                GroupCallMessagesController.d((GroupCallMessagesController) obj2, this.b, this.c, (byte[]) obj);
                break;
            case 4:
                LaunchActivity.m1((LaunchActivity) obj2, this.b, this.c, (ChatActivity) obj);
                break;
            case 5:
                LiveCommentsView.o((LiveCommentsView) obj2, this.b, (TLRPC.TL_textWithEntities) obj, this.c);
                break;
            case 6:
                ((MediaDataController) obj2).opex_lambda$saveDraftReplyMessage$194(this.b, this.c, (TLRPC.Message) obj);
                break;
            case 7:
                ((MediaDataController) obj2).opex_lambda$loadPinnedMessages$163(this.b, this.c, (ArrayList) obj);
                break;
            case 8:
                ((MessagesStorage) obj2).opex_lambda$loadPendingTasks$35(this.b, this.c, (TLRPC.TL_messages_deleteScheduledMessages) obj);
                break;
            case 9:
                ((MessagesStorage) obj2).opex_lambda$loadPendingTasks$27(this.b, (TLRPC.InputPeer) obj, this.c);
                break;
            case 10:
                ((MessagesStorage) obj2).opex_lambda$getUnreadMention$177(this.b, this.c, (MessagesStorage.IntCallback) obj);
                break;
            case 11:
                ((NotificationsSettingsFacade) obj2).opex_lambda$applyDialogNotificationsSettings$1(this.b, this.c, (TLRPC.PeerNotifySettings) obj);
                break;
            case 12:
                xa4 xa4Var = (xa4) obj2;
                ib4 ib4Var = (ib4) obj;
                gg b2 = cy8.b("PUT", lb4.r("/v1/me/badge"), null, lb4.q(), null, null, "{\"document_id\":" + this.b + "}", 15000);
                AndroidUtilities.runOnUIThread(new wb(b2 != null && b2.b / 100 == 2, xa4Var, ib4Var, this.c, b2));
                break;
            case 13:
                ((SecretChatHelper) obj2).opex_lambda$resendMessages$15(this.b, (TLRPC.EncryptedChat) obj, this.c);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                StarGiftSheet.M4((StarGiftSheet) obj2, this.b, this.c, (Utilities.Callback) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                StoryCaptions.f((StoryCaptions) obj2, this.b, this.c, (StoryCaptions.Source) obj);
                break;
            default:
                String str3 = (String) obj;
                ov6 ov6Var = ((nv6) obj2).b;
                String str4 = et6.a;
                xa1 xa1Var2 = ((sr1) ov6Var).a.s;
                wc K2 = xa1Var2.K();
                xa1Var2.L(K2, 1016, new ta1(K2, str3, this.c, this.b));
                break;
        }
    }

    public /* synthetic */ oo(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    public /* synthetic */ oo(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ oo(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
