package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.text.TextUtils;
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
import org.telegram.tlgen.*;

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

    private static MessageObject copyMessage(MessageObject source, int options) {
        if (source == null || source.messageOwner == null) {
            return null;
        }
        TLRPC.Message message = source.messageOwner;
        TLRPC.Message copy = message instanceof TLRPC.TL_messageService
                ? new TLRPC.TL_messageService() : new TLRPC.TL_message();
        copy.id = message.id;
        copy.from_id = message.from_id;
        copy.from_boosts_applied = message.from_boosts_applied;
        copy.peer_id = message.peer_id;
        copy.saved_peer_id = message.saved_peer_id;
        copy.date = message.date;
        copy.expire_date = message.expire_date;
        copy.action = message.action;
        copy.message = message.message;
        copy.media = message.media;
        copy.flags = message.flags;
        copy.flags2 = message.flags2;
        copy.mentioned = message.mentioned;
        copy.media_unread = message.media_unread;
        copy.out = message.out;
        copy.unread = message.unread;
        copy.entities = message.entities;
        copy.via_bot_name = message.via_bot_name;
        copy.reply_markup = message.reply_markup;
        copy.views = message.views;
        copy.forwards = message.forwards;
        copy.replies = message.replies;
        copy.edit_date = message.edit_date;
        copy.silent = message.silent;
        copy.post = message.post;
        copy.from_scheduled = message.from_scheduled;
        copy.legacy = message.legacy;
        copy.reactions_are_possible = message.reactions_are_possible;
        copy.edit_hide = message.edit_hide;
        copy.pinned = message.pinned;
        copy.fwd_from = message.fwd_from;
        copy.via_bot_id = message.via_bot_id;
        copy.via_business_bot_id = message.via_business_bot_id;
        copy.reply_to = message.reply_to;
        copy.post_author = message.post_author;
        copy.grouped_id = message.grouped_id;
        copy.reactions = message.reactions;
        copy.restriction_reason = message.restriction_reason;
        copy.ttl_period = message.ttl_period;
        copy.effect = message.effect;
        copy.noforwards = message.noforwards;
        copy.invert_media = message.invert_media;
        copy.offline = message.offline;
        copy.factcheck = message.factcheck;
        copy.paid_message_stars = message.paid_message_stars;
        copy.suggested_post = message.suggested_post;
        copy.from_rank = message.from_rank;
        copy.guestchat_via_from = message.guestchat_via_from;
        copy.rich_message = message.rich_message;
        copy.send_state = message.send_state;
        copy.fwd_msg_id = message.fwd_msg_id;
        copy.attachPath = message.attachPath;
        copy.params = message.params;
        copy.random_id = message.random_id;
        copy.local_id = message.local_id;
        copy.dialog_id = message.dialog_id;
        copy.ttl = message.ttl;
        copy.layer = message.layer;
        copy.with_my_score = message.with_my_score;
        copy.replyMessage = message.replyMessage;
        copy.realId = message.realId;
        copy.stickerVerified = message.stickerVerified;
        copy.isThreadMessage = message.isThreadMessage;
        copy.voiceTranscription = message.voiceTranscription;
        copy.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        copy.voiceTranscriptionRated = message.voiceTranscriptionRated;
        copy.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        copy.voiceTranscriptionForce = message.voiceTranscriptionForce;
        copy.voiceTranscriptionId = message.voiceTranscriptionId;
        copy.premiumEffectWasPlayed = true;
        copy.originalLanguage = message.originalLanguage;
        copy.translatedToLanguage = message.translatedToLanguage;
        copy.translatedText = message.translatedText;
        copy.translatedRichMessage = message.translatedRichMessage;
        copy.translatedVoiceTranscription = message.translatedVoiceTranscription;
        copy.translatedPoll = message.translatedPoll;
        copy.replyStory = message.replyStory;
        copy.summarizedOpen = message.summarizedOpen;
        copy.summaryText = message.summaryText;
        copy.translatedSummaryLanguage = message.translatedSummaryLanguage;
        copy.translatedSummaryText = message.translatedSummaryText;

        if ((options & 8) != 0) {
            copy.reactions = null;
        }
        if ((options & 32) != 0) {
            copy.flags &= ~1024;
            copy.views = 0;
            copy.forwards = 0;
            copy.replies = null;
        }
        if (copy.action == null && (options & 4) != 0 && (copy.media instanceof TLRPC.TL_messageMediaPhoto
                || copy.media instanceof TLRPC.TL_messageMediaDocument
                || copy.media instanceof TLRPC.TL_messageMediaWebPage
                || copy.media instanceof TLRPC.TL_messageMediaPaidMedia
                || copy.media instanceof TLRPC.TL_messageMediaStory)) {
            copy.media = new TLRPC.TL_messageMediaEmpty();
            copy.grouped_id = 0;
            if (TextUtils.isEmpty(copy.message)) {
                return null;
            }
        }

        MessageObject result = new MessageObject(source.currentAccount, copy, source.replyMessageObject, true, true);
        result.notime = (options & 16) != 0;
        result.isSpoilersRevealed = source.isSpoilersRevealed;
        result.isMediaSpoilersRevealed = source.isMediaSpoilersRevealed;
        result.forceAvatar = source.forceAvatar;
        result.customAvatarDrawable = source.customAvatarDrawable;
        result.customName = source.customName;
        result.localGroupId = copy.grouped_id == 0 ? 0 : source.localGroupId;
        return result;
    }

    private static void groupMessages(d75 result) {
        ArrayList<MessageObject> messages = result.a;
        int start = 0;
        while (start < messages.size()) {
            long groupId = messages.get(start).getGroupId();
            if (groupId == 0) {
                start++;
                continue;
            }
            int end = start + 1;
            while (end < messages.size() && messages.get(end).getGroupId() == groupId) {
                end++;
            }
            if (end - start > 1 && result.b.get(groupId) == null) {
                MessageObject.GroupedMessages group = new MessageObject.GroupedMessages();
                group.groupId = groupId;
                for (int index = start; index < end; index++) {
                    group.messages.add(messages.get(index));
                }
                group.calculate();
                if (group.posArray.size() == end - start) {
                    result.b.put(groupId, group);
                    start = end;
                    continue;
                }
            }
            while (start < end) {
                MessageObject message = messages.get(start++);
                message.messageOwner.grouped_id = 0;
                message.localGroupId = 0;
            }
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ConnectionsManager.opex_lambda$onIntegrityCheckClassic$28(i2, (String) obj2, (String) obj, i);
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
                ((MessagesController) obj2).opex_lambda$getDifference$368((TLGen_updates_Difference) obj, i2, i);
                break;
            case 4:
                MessagesController.DialogPhotos.d((MessagesController.DialogPhotos) obj2, (TLGen_photos_Photos) obj, i2, i);
                break;
            case 5:
                MessagesController.DialogPhotos.b((MessagesController.DialogPhotos) obj2, (TLGen_messages_Messages) obj, i2, i);
                break;
            case 6:
                ((MessagesStorage) obj2).opex_lambda$saveSecretParams$13(i2, i, (byte[]) obj);
                break;
            case 7:
                NotificationCenter.e((NotificationCenter) obj2, i2, (Object[]) obj, i);
                break;
            case 8:
                i75 i75Var = (i75) obj2;
                ArrayList<?> sources = (ArrayList<?>) obj;
                d75 result = new d75();
                for (int index = 0, size = sources.size(); index < size; index++) {
                    MessageObject copy = copyMessage((MessageObject) sources.get(index), i2);
                    if (copy != null) {
                        result.a.add(copy);
                    }
                }
                groupMessages(result);
                AndroidUtilities.runOnUIThread(new b01(i75Var, i, result, i2, (byte) 9));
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
