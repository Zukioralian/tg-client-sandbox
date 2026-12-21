package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messageMediaEmpty;

public final /* synthetic */ class b01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b01(int i, int i2, String str, String str2) {
        this.a = (byte) 0;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0209, code lost:

        if (android.text.TextUtils.isEmpty(((org.telegram.tgnet.TLRPC.Message) r15).message) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0289, code lost:

        r5 = r3 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x028c, code lost:

        if (r5 <= 1) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x028e, code lost:

        r7 = r12.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0294, code lost:

        if (r7.get(r1) != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0296, code lost:

        r9 = new org.telegram.messenger.MessageObject.GroupedMessages();
        r9.groupId = r1;
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x029e, code lost:

        if (r11 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02a0, code lost:

        r9.messages.add((org.telegram.messenger.MessageObject) r8.get(r11));
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02ae, code lost:

        r9.calculate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02b7, code lost:

        if (r9.posArray.size() != r5) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02b9, code lost:

        r7.put(r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02bd, code lost:

        if (r4 >= r3) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02bf, code lost:

        r1 = (org.telegram.messenger.MessageObject) r8.get(r4);
        r1.messageOwner.grouped_id = 0;
        r1.localGroupId = 0;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02d0, code lost:

        if (r4 >= r3) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02d2, code lost:

        r1 = (org.telegram.messenger.MessageObject) r8.get(r4);
        r1.messageOwner.grouped_id = 0;
        r1.localGroupId = 0;
        r4 = r4 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        TLRPC.MessageReplies messageReplies;
        TLRPC.Message message;
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$onIntegrityCheckClassic$28(i2, (String) obj2, (String) obj, i);
                break;
            case 1:
                xr1 xr1Var = ((sr1) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                xr1Var.i1(surface);
                xr1Var.U = surface;
                xr1Var.X0(i2, i);
                break;
            case 2:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj2;
                layoutParams.leftMargin = i2;
                layoutParams.rightMargin = i;
                ((View) obj).setLayoutParams(layoutParams);
                break;
            case 3:
                ((MessagesController) obj2).lambda$getDifference$368((TLRPC.updates_Difference) obj, i2, i);
                break;
            case 4:
                ((MessagesController.DialogPhotos) obj2).lambda$load$0((TLRPC.photos_Photos) obj, i2, i);
                break;
            case 5:
                ((MessagesController.DialogPhotos) obj2).lambda$load$2((TLRPC.messages_Messages) obj, i2, i);
                break;
            case 6:
                ((MessagesStorage) obj2).lambda$saveSecretParams$13(i2, i, (byte[]) obj);
                break;
            case 7:
                NotificationCenter.e((NotificationCenter) obj2, i2, (Object[]) obj, i);
                break;
            case 8:
                i75 i75Var = (i75) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                d75 d75Var = new d75();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    int i4 = this.b;
                    ArrayList arrayList3 = d75Var.a;
                    if (i3 >= size) {
                        while (r4 < arrayList3.size()) {
                            long groupId = ((MessageObject) arrayList3.get(r4)).getGroupId();
                            int i5 = r4 + 1;
                            while (groupId != 0 && i5 < arrayList3.size() && ((MessageObject) arrayList3.get(i5)).getGroupId() == groupId) {
                                i5++;
                            }
                            r4 = i5;
                        }
                        AndroidUtilities.runOnUIThread(new b01((Object) i75Var, this.c, (Object) d75Var, i4, (byte) 9));
                        break;
                    } else {
                        Object obj3 = arrayList2.get(i3);
                        i3++;
                        MessageObject messageObject = (MessageObject) obj3;
                        if (messageObject == null || (message = messageObject.messageOwner) == null) {
                            arrayList = arrayList2;
                            messageReplies = null;
                        } else {
                            TLRPC.TL_messageService tL_messageService = message instanceof TLRPC.TL_messageService ? new TLRPC.TL_messageService() : new TLRPC.TL_message();
                            ((TLRPC.Message) tL_messageService).id = message.id;
                            ((TLRPC.Message) tL_messageService).from_id = message.from_id;
                            ((TLRPC.Message) tL_messageService).from_boosts_applied = message.from_boosts_applied;
                            ((TLRPC.Message) tL_messageService).peer_id = message.peer_id;
                            ((TLRPC.Message) tL_messageService).saved_peer_id = message.saved_peer_id;
                            ((TLRPC.Message) tL_messageService).date = message.date;
                            ((TLRPC.Message) tL_messageService).expire_date = message.expire_date;
                            TLRPC.MessageAction messageAction = message.action;
                            ((TLRPC.Message) tL_messageService).action = messageAction;
                            ((TLRPC.Message) tL_messageService).message = message.message;
                            TLRPC.MessageMedia messageMedia = message.media;
                            ((TLRPC.Message) tL_messageService).media = messageMedia;
                            int i6 = message.flags;
                            ((TLRPC.Message) tL_messageService).flags = i6;
                            ((TLRPC.Message) tL_messageService).flags2 = message.flags2;
                            ((TLRPC.Message) tL_messageService).mentioned = message.mentioned;
                            ((TLRPC.Message) tL_messageService).media_unread = message.media_unread;
                            ((TLRPC.Message) tL_messageService).out = message.out;
                            ((TLRPC.Message) tL_messageService).unread = message.unread;
                            ((TLRPC.Message) tL_messageService).entities = message.entities;
                            ((TLRPC.Message) tL_messageService).via_bot_name = message.via_bot_name;
                            ((TLRPC.Message) tL_messageService).reply_markup = message.reply_markup;
                            ((TLRPC.Message) tL_messageService).views = message.views;
                            ((TLRPC.Message) tL_messageService).forwards = message.forwards;
                            ((TLRPC.Message) tL_messageService).replies = message.replies;
                            ((TLRPC.Message) tL_messageService).edit_date = message.edit_date;
                            ((TLRPC.Message) tL_messageService).silent = message.silent;
                            ((TLRPC.Message) tL_messageService).post = message.post;
                            ((TLRPC.Message) tL_messageService).from_scheduled = message.from_scheduled;
                            ((TLRPC.Message) tL_messageService).legacy = message.legacy;
                            ((TLRPC.Message) tL_messageService).reactions_are_possible = message.reactions_are_possible;
                            ((TLRPC.Message) tL_messageService).edit_hide = message.edit_hide;
                            ((TLRPC.Message) tL_messageService).pinned = message.pinned;
                            ((TLRPC.Message) tL_messageService).fwd_from = message.fwd_from;
                            arrayList = arrayList2;
                            ((TLRPC.Message) tL_messageService).via_bot_id = message.via_bot_id;
                            ((TLRPC.Message) tL_messageService).via_business_bot_id = message.via_business_bot_id;
                            ((TLRPC.Message) tL_messageService).reply_to = message.reply_to;
                            ((TLRPC.Message) tL_messageService).post_author = message.post_author;
                            ((TLRPC.Message) tL_messageService).grouped_id = message.grouped_id;
                            ((TLRPC.Message) tL_messageService).reactions = message.reactions;
                            ((TLRPC.Message) tL_messageService).restriction_reason = message.restriction_reason;
                            ((TLRPC.Message) tL_messageService).ttl_period = message.ttl_period;
                            ((TLRPC.Message) tL_messageService).effect = message.effect;
                            ((TLRPC.Message) tL_messageService).noforwards = message.noforwards;
                            ((TLRPC.Message) tL_messageService).invert_media = message.invert_media;
                            ((TLRPC.Message) tL_messageService).offline = message.offline;
                            ((TLRPC.Message) tL_messageService).factcheck = message.factcheck;
                            ((TLRPC.Message) tL_messageService).paid_message_stars = message.paid_message_stars;
                            ((TLRPC.Message) tL_messageService).suggested_post = message.suggested_post;
                            ((TLRPC.Message) tL_messageService).from_rank = message.from_rank;
                            ((TLRPC.Message) tL_messageService).guestchat_via_from = message.guestchat_via_from;
                            ((TLRPC.Message) tL_messageService).rich_message = message.rich_message;
                            ((TLRPC.Message) tL_messageService).send_state = message.send_state;
                            ((TLRPC.Message) tL_messageService).fwd_msg_id = message.fwd_msg_id;
                            ((TLRPC.Message) tL_messageService).attachPath = message.attachPath;
                            ((TLRPC.Message) tL_messageService).params = message.params;
                            ((TLRPC.Message) tL_messageService).random_id = message.random_id;
                            ((TLRPC.Message) tL_messageService).local_id = message.local_id;
                            ((TLRPC.Message) tL_messageService).dialog_id = message.dialog_id;
                            ((TLRPC.Message) tL_messageService).ttl = message.ttl;
                            ((TLRPC.Message) tL_messageService).layer = message.layer;
                            ((TLRPC.Message) tL_messageService).with_my_score = message.with_my_score;
                            ((TLRPC.Message) tL_messageService).replyMessage = message.replyMessage;
                            ((TLRPC.Message) tL_messageService).realId = message.realId;
                            ((TLRPC.Message) tL_messageService).stickerVerified = message.stickerVerified;
                            ((TLRPC.Message) tL_messageService).isThreadMessage = message.isThreadMessage;
                            ((TLRPC.Message) tL_messageService).voiceTranscription = message.voiceTranscription;
                            ((TLRPC.Message) tL_messageService).voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                            ((TLRPC.Message) tL_messageService).voiceTranscriptionRated = message.voiceTranscriptionRated;
                            ((TLRPC.Message) tL_messageService).voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                            ((TLRPC.Message) tL_messageService).voiceTranscriptionForce = message.voiceTranscriptionForce;
                            ((TLRPC.Message) tL_messageService).voiceTranscriptionId = message.voiceTranscriptionId;
                            ((TLRPC.Message) tL_messageService).premiumEffectWasPlayed = true;
                            ((TLRPC.Message) tL_messageService).originalLanguage = message.originalLanguage;
                            ((TLRPC.Message) tL_messageService).translatedToLanguage = message.translatedToLanguage;
                            ((TLRPC.Message) tL_messageService).translatedText = message.translatedText;
                            ((TLRPC.Message) tL_messageService).translatedRichMessage = message.translatedRichMessage;
                            ((TLRPC.Message) tL_messageService).translatedVoiceTranscription = message.translatedVoiceTranscription;
                            ((TLRPC.Message) tL_messageService).translatedPoll = message.translatedPoll;
                            ((TLRPC.Message) tL_messageService).replyStory = message.replyStory;
                            ((TLRPC.Message) tL_messageService).summarizedOpen = message.summarizedOpen;
                            ((TLRPC.Message) tL_messageService).summaryText = message.summaryText;
                            ((TLRPC.Message) tL_messageService).translatedSummaryLanguage = message.translatedSummaryLanguage;
                            ((TLRPC.Message) tL_messageService).translatedSummaryText = message.translatedSummaryText;
                            if ((i4 & 8) != 0) {
                                messageReplies = null;
                                ((TLRPC.Message) tL_messageService).reactions = null;
                            } else {
                                messageReplies = null;
                            }
                            if ((i4 & 32) != 0) {
                                ((TLRPC.Message) tL_messageService).flags = i6 & (-1025);
                                r4 = 0;
                                ((TLRPC.Message) tL_messageService).views = 0;
                                ((TLRPC.Message) tL_messageService).forwards = 0;
                                ((TLRPC.Message) tL_messageService).replies = messageReplies;
                            } else {
                                r4 = 0;
                            }
                            if (messageAction == null && (i4 & 4) != 0 && ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) || (messageMedia instanceof TLRPC.TL_messageMediaDocument) || (messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (messageMedia instanceof TLRPC.TL_messageMediaStory))) {
                                ((TLRPC.Message) tL_messageService).media = new TLRPC.TL_messageMediaEmpty();
                                ((TLRPC.Message) tL_messageService).grouped_id = 0L;
                                break;
                            }
                            TLRPC.MessageReplies messageObject2 = new MessageObject(messageObject.currentAccount, (TLRPC.Message) tL_messageService, messageObject.replyMessageObject, true, true);
                            messageObject2.notime = (i4 & 16) != 0 ? 1 : r4;
                            messageObject2.isSpoilersRevealed = messageObject.isSpoilersRevealed;
                            messageObject2.isMediaSpoilersRevealed = messageObject.isMediaSpoilersRevealed;
                            messageObject2.forceAvatar = messageObject.forceAvatar;
                            messageObject2.customAvatarDrawable = messageObject.customAvatarDrawable;
                            messageObject2.customName = messageObject.customName;
                            messageObject2.localGroupId = ((TLRPC.Message) tL_messageService).grouped_id == 0 ? 0L : messageObject.localGroupId;
                            messageReplies = messageObject2;
                        }
                        if (messageReplies != null) {
                            arrayList3.add(messageReplies);
                        }
                        arrayList2 = arrayList;
                    }
                }
                break;
            default:
                i75 i75Var2 = (i75) obj2;
                d75 d75Var2 = (d75) obj;
                if (!i75Var2.W && i2 == i75Var2.R) {
                    r75 r75Var = i75Var2.d;
                    r75Var.w = i;
                    r75Var.t = d75Var2;
                    r75Var.f.setAdapter(new q75(r75Var));
                    r75Var.requestLayout();
                    i75Var2.N = 0;
                    i75Var2.O = 2;
                    i75Var2.P = SystemClock.elapsedRealtime() + 1500;
                    i75Var2.n.setVisibility(i75Var2.H != null ? 8 : 0);
                    i75Var2.t0(0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b01(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ b01(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ b01(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
