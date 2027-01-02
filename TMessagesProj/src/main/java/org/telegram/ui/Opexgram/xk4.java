package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.BulletinFactory;

public abstract class xk4 {
    public static final HashSet a = new HashSet();

    public static boolean a(MessageObject messageObject) {
        TLGen_Poll poll;
        ArrayList arrayList;
        if (messageObject == null) {
            return false;
        }
        AtomicLong atomicLong = uf4.a;
        if (!uf4.i("poll_results_preview", true) || messageObject.scheduled) {
            return false;
        }
        TLRPC.MessageMedia media = MessageObject.getMedia(messageObject.messageOwner);
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = media instanceof TLRPC.TL_messageMediaPoll ? (TLRPC.TL_messageMediaPoll) media : null;
        if (tL_messageMediaPoll == null || (poll = tL_messageMediaPoll.poll) == null || tL_messageMediaPoll.results == null || poll.closed || poll.quiz || poll.creator || poll.hide_results_until_close || (arrayList = poll.answers) == null || arrayList.isEmpty() || tL_messageMediaPoll.results.total_voters <= 0 || MessageObject.isVoteResultsIsNotEmpty(tL_messageMediaPoll)) {
            return false;
        }
        TLGen_Poll poll2 = tL_messageMediaPoll.poll;
        return poll2.public_voters || !poll2.revoting_disabled;
    }

    public static void b(BaseFragment baseFragment, ChatMessageCell chatMessageCell, MessageObject messageObject, TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        if (tL_messageMediaPoll.poll.revoting_disabled) {
            if (baseFragment.getContext() != null) {
                w80.w(BulletinFactory.of(baseFragment), R.string.ErrorOccurred);
            }
        } else {
            AtomicLong atomicLong = uf4.a;
            if (uf4.i("poll_peek_warned", false)) {
                e(baseFragment, chatMessageCell, messageObject, tL_messageMediaPoll);
            } else {
                of4.r(R.string.Cancel, new AlertDialog.Builder(baseFragment.getContext(), baseFragment.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramPollPeekTitle)).setMessage(LocaleController.getString(R.string.OpexgramPollPeekText)).setPositiveButton(LocaleController.getString(R.string.OpexgramPollPeekButton), new rj(baseFragment, chatMessageCell, messageObject, tL_messageMediaPoll, (byte) 14)), null);
            }
        }
    }

    public static void c(int i, ChatMessageCell chatMessageCell, MessageObject messageObject) {
        if (chatMessageCell.getMessageObject() == messageObject) {
            chatMessageCell.opexgramShowPollResults();
            return;
        }
        messageObject.forceShowPollResults = true;
        NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
        int i2 = NotificationCenter.didUpdatePollResults;
        Long valueOf = Long.valueOf(messageObject.getPollId());
        TLRPC.MessageMedia media = MessageObject.getMedia(messageObject.messageOwner);
        TLRPC.TL_messageMediaPoll pollMedia = media instanceof TLRPC.TL_messageMediaPoll ? (TLRPC.TL_messageMediaPoll) media : null;
        notificationCenter.postNotificationName(i2, new Object[]{valueOf, null, pollMedia.results});
    }

    public static ArrayList d(TLRPC.TL_messageMediaPoll tL_messageMediaPoll, byte[] bArr) {
        if (!MessageObject.isVoteResultsIsNotEmpty(tL_messageMediaPoll)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        for (int i = 0; i < size; i++) {
            TLGen_PollAnswerVoters pollAnswerVoters = (TLGen_PollAnswerVoters) tL_messageMediaPoll.results.results.get(i);
            TLGen_PollAnswerVoters_pollAnswerVoters tL_pollAnswerVoters = new TLGen_PollAnswerVoters_pollAnswerVoters();
            ((TLGen_PollAnswerVoters) tL_pollAnswerVoters).flags = 4;
            ((TLGen_PollAnswerVoters) tL_pollAnswerVoters).option = pollAnswerVoters.option;
            ((TLGen_PollAnswerVoters) tL_pollAnswerVoters).voters = (pollAnswerVoters.chosen && Arrays.equals(pollAnswerVoters.option, bArr)) ? Math.max(0, pollAnswerVoters.voters - 1) : pollAnswerVoters.voters;
            arrayList.add(tL_pollAnswerVoters);
        }
        return arrayList;
    }

    public static void e(BaseFragment baseFragment, ChatMessageCell chatMessageCell, MessageObject messageObject, TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        int currentAccount = baseFragment.getCurrentAccount();
        byte[] bArr = ((TLRPC.PollAnswer) tL_messageMediaPoll.poll.answers.get(0)).option;
        int i = tL_messageMediaPoll.results.total_voters;
        ArrayList<TLRPC.PollAnswer> arrayList = new ArrayList<>();
        arrayList.add((TLRPC.PollAnswer) tL_messageMediaPoll.poll.answers.get(0));
        SendMessagesHelper sendMessagesHelper = SendMessagesHelper.getInstance(currentAccount);
        a.add(Long.valueOf(messageObject.getPollId()));
        sendMessagesHelper.sendVote(messageObject, arrayList, new fi1(tL_messageMediaPoll, bArr, sendMessagesHelper, messageObject, baseFragment, i, currentAccount, chatMessageCell));
    }
}
