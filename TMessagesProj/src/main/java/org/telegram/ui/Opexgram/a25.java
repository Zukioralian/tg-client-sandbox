package org.telegram.ui.Opexgram;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.R;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.SendMessageChatArguments;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SearchViewPager;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Components.TopicsSidePanel;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.MultiLayoutTypingAnimator;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.QrShare.QrScanOverlay;
import org.telegram.ui.QrShare.QrShareActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.SuggestClearDatabaseBottomSheet;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationSetupActivity;
import org.telegram.ui.iv.RichTableCell;
import org.telegram.ui.iv.RichTableCellHost;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

public final /* synthetic */ class a25 implements AlertDialog.OnButtonClickListener, StarGiftSheet.BoughtGiftCallback, Utilities.Callback5, CameraView.CameraViewDelegate, QrEmojiPanel.BoundsDraw, DialogsActivity.DialogsActivityDelegate, Continuation, RecyclerListView.OnItemClickListenerExtended, MultiLayoutTypingAnimator.Renderer, EditTextCaption.EditTextCaptionDelegate, BroadcastController.Cancellable, NativeLifecycleLock.NativePointerRunnable, li5, MediaDataController.KeywordResultCallback, QuickAckDelegate, MessagesStorage.BooleanCallback, m01, PollCreateActivity.PollCreateActivityDelegate, RecyclerListView.OnItemLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a25(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view, int i, float f, float f2) {
    }

    private final void b(View view, int i, float f, float f2) {
    }

    private final void c(View view, int i, float f, float f2) {
    }

    @Override // m01
    public final void accept(Object obj) {
        ra6 ra6Var = (ra6) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        p61 p61Var = (p61) obj;
        qa6 qa6Var = new qa6(p61Var.b, su0.d(p61Var.a, p61Var.c));
        ra6Var.c.add(qa6Var);
        long j = p61Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = ra6Var.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            ra6Var.a(qa6Var);
        }
    }

    @Override // li5
    public final Object apply(Object obj) {
        ni5 ni5Var = (ni5) this.b;
        zr zrVar = (zr) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ir irVar = ni5Var.d;
        ArrayList d = ni5Var.d(sQLiteDatabase, zrVar, irVar.b);
        for (o05 o05Var : o05.values()) {
            if (o05Var != zrVar.c) {
                int size = irVar.b - d.size();
                if (size <= 0) {
                    break;
                }
                di a = zr.a();
                a.V(zrVar.a);
                if (o05Var == null) {
                    f67.j("Null priority");
                    return null;
                }
                a.d = o05Var;
                a.c = zrVar.b;
                d.addAll(ni5Var.d(sQLiteDatabase, a.p(), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((rr) d.get(i)).a);
            if (i < d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new mi5(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            rr rrVar = (rr) listIterator.next();
            long j2 = rrVar.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                ag c = rrVar.c.c();
                for (Object o : (Set) hashMap.get(Long.valueOf(j2))) {
                    mi5 mi5Var = (mi5) o;
                    c.a(mi5Var.a, mi5Var.b);
                }
                listIterator.set(new rr(j2, rrVar.b, c.d()));
            }
        }
        return d;
    }

    public final boolean canSelectStories() {
        return false;
    }

    @Override // org.telegram.messenger.broadcast.BroadcastController.Cancellable
    public final void cancel() {
        ((RtmpStreamPlayer) this.b).opex_lambda$schedule$7((ci5) this.c);
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        MessageObject messageObject;
        TLRPC.TL_forumTopic findTopic;
        TLRPC.Message message;
        i75 i75Var = (i75) this.b;
        File file = (File) this.c;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            MessagesStorage.TopicKey topicKey = (MessagesStorage.TopicKey) obj;
            int i4 = i75Var.c;
            long j = topicKey.dialogId;
            if (topicKey.topicId != 0 && j < 0) {
                MessagesController messagesController = MessagesController.getInstance(i4);
                if (!messagesController.isMonoForum(topicKey.dialogId) && (findTopic = messagesController.getTopicsController().findTopic(-topicKey.dialogId, topicKey.topicId)) != null && (message = findTopic.topicStartMessage) != null) {
                    MessageObject messageObject2 = new MessageObject(i4, message, false, false);
                    messageObject2.isTopicMainMessage = true;
                    messageObject = messageObject2;
                    SendMessagesHelper.prepareSendingPhoto(AccountInstance.getInstance(i4), file.getAbsolutePath(), null, j, null, messageObject, null, null, null, null, null, 0, null, true, 0, 0, SendMessageChatArguments.EMPTY);
                }
            }
            messageObject = null;
            SendMessagesHelper.prepareSendingPhoto(AccountInstance.getInstance(i4), file.getAbsolutePath(), null, j, null, messageObject, null, null, null, null, null, 0, null, true, 0, 0, SendMessageChatArguments.EMPTY);
        }
        dialogsActivity.finishFragment();
        if (topicsFragment != null) {
            topicsFragment.finishFragment();
        }
        x93.t(R.string.OpexgramQuoteSent, BulletinFactory.of(i75Var.a), R.raw.forward);
        return true;
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void draw(Canvas canvas, float f, float f2, float f3, float f4) {
        QrShareActivity.n((QrShareActivity) this.b, (QrEmojiPanel.Tabs) this.c, canvas, f, f2, f3, f4);
    }

    public final boolean hasDoubleTap(View view, int i) {
        byte b = this.a;
        return false;
    }

    public final void onBoughtGift(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        ProfileGiftsContainer.Page.s((ProfileGiftsContainer.Page) this.b, (TLGen_SavedStarGift) this.c, tL_starGiftUnique, j, z);
    }

    public final void onCameraInit() {
        QrScanOverlay.e((QrScanOverlay) this.b, (CameraView) this.c);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ProfileActivity.W1((ProfileActivity) obj2, (CheckBoxCell[]) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                om4 om4Var = ((gk5) obj2).b;
                mm4 e = om4Var.e((String) obj);
                if (e != null && e.l != 1) {
                    om4Var.c.remove(e);
                    om4Var.k(false);
                    om4Var.h();
                    om4Var.j();
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                SearchViewPager.s((SearchViewPager) obj2, (ArrayList) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                SelectChatUserSheet.o0((SelectChatUserSheet) obj2, (TLGen_User) obj, alertDialog, i);
                break;
            case 21:
                StickersDialogs.f((Runnable) obj2, (TLRPC.StickerSet) obj, alertDialog, i);
                break;
            case 23:
                SuggestClearDatabaseBottomSheet.l0((SuggestClearDatabaseBottomSheet) obj2, (BaseFragment) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ThemeActivity.j((ThemeActivity) obj2, (d86) obj, alertDialog, i);
                break;
            default:
                TwoStepVerificationSetupActivity.a0((TwoStepVerificationSetupActivity) obj2, (byte[]) obj, alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
        byte b = this.a;
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ResaleGiftsFragment.SelectGiftSheet.r0((ResaleGiftsFragment.SelectGiftSheet) obj2, (ResaleGiftsFragment.SelectGiftSheet.State) obj, view, i, f, f2);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ThemeActivity.i((ThemeActivity) obj2, (Context) obj, view, i, f, f2);
                break;
            default:
                UniversalRecyclerView.j0((UniversalRecyclerView) obj2, (Utilities.Callback5) obj, view, i, f, f2);
                break;
        }
    }

    public final void onSpansChanged() {
        RichTableCell.e((RichTableCell) this.b, (RichTableCellHost) this.c);
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    /* renamed from: run */
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.a;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 2:
                ProfileGiftsContainer.UnpinSheet.m0((ProfileGiftsContainer.UnpinSheet) obj7, (ButtonWithCounterView) obj6, (UItem) obj, (View) obj2, (Integer) obj3, (Float) obj4, (Float) obj5);
                break;
            case 6:
                RecyclerListView.k((RecyclerListView) obj7, (Canvas) obj6, (Float) obj, (Float) obj2, (Float) obj3, (Float) obj4, (Float) obj5);
                break;
            default:
                SharedMediaLayout.q0((SharedMediaLayout) obj7, (SharedMediaLayout.InternalListView) obj6, (Canvas) obj, (RectF) obj2, (Float) obj3, (Float) obj4, (Float) obj5);
                break;
        }
    }

    public final void sendPoll(TLRPC.MessageMedia messageMedia, ArrayList arrayList, boolean z, int i) {
        TodoItemMenu.k((TodoItemMenu) this.b, (ChatActivity) this.c, messageMedia, arrayList, z, i);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        pr1 pr1Var = (pr1) this.b;
        String str = (String) this.c;
        synchronized (pr1Var) {
            ((qi) pr1Var.c).remove(str);
        }
        return task;
    }

    @Override // org.telegram.ui.MultiLayoutTypingAnimator.Renderer
    public final void draw(Canvas canvas) {
        ((RichMessageLayout.RichThinkingBlock) this.b).opex_lambda$onDrawFaded$0((View) this.c, canvas);
    }

    public final boolean onItemClick(View view, int i) {
        return TopicsSidePanel.e((TopicsSidePanel) this.b, (TopicsSidePanel.Delegate) this.c, view, i);
    }

    public final void run(long j) {
        RtpReceiver.c((RtpReceiver) this.b, (RtpReceiver.Observer) this.c, j);
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        ((SendMessagesHelper) this.b).opex_lambda$performSendMessageRequest$108((TLRPC.Message) this.c);
    }

    @Override // org.telegram.messenger.MediaDataController.KeywordResultCallback
    public final void run(ArrayList arrayList, String str) {
        SelectAnimatedEmojiDialog.h((LinkedHashSet) this.b, (Runnable) this.c, arrayList, str);
    }

    @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
    public final void run(boolean z) {
        SharedMediaLayout.b((SharedMediaLayout) this.b, (TLGen_User) this.c, z);
    }
}
