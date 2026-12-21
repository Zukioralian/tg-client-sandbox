package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_channels_editAdmin;
import org.telegram.tgnet.TLRPC$TL_contact;
import org.telegram.tgnet.TLRPC$TL_messages_editChatAdmin;
import org.telegram.tgnet.TLRPC$TL_messages_invitedUsers;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.NewContactBottomSheet;

public final /* synthetic */ class mc3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mc3(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((MediaDataController) obj3).lambda$putEmojiKeywords$217((TLRPC.TL_emojiKeywordsDifference) obj2, (String) obj);
                break;
            case 1:
                ((MediaDataController) obj3).lambda$preloadPremiumPreviewStickers$207((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 2:
                uk3 uk3Var = (uk3) obj;
                xa1 xa1Var = ((ue3) obj3).c;
                gb5 f = ((pj2) obj2).f();
                ag agVar = xa1Var.d;
                xr1 xr1Var = xa1Var.h;
                xr1Var.getClass();
                agVar.b = sj2.q(f);
                if (!f.isEmpty()) {
                    agVar.e = (uk3) f.get(0);
                    uk3Var.getClass();
                    agVar.f = uk3Var;
                }
                if (((uk3) agVar.d) == null) {
                    agVar.d = ag.f(xr1Var, (sj2) agVar.b, (uk3) agVar.e, (hg6) agVar.a);
                }
                agVar.l(xr1Var.q0());
                break;
            case 3:
                wi3 wi3Var = (wi3) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ui3 ui3Var = wi3Var.u;
                if (ui3Var != null) {
                    wi3Var.t.i0(ui3Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    wi3Var.h.M();
                    wi3Var.g.r();
                }
                countDownLatch.countDown();
                break;
            case 4:
                si3 si3Var = (si3) obj3;
                rh3 rh3Var = (rh3) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                wi3 wi3Var2 = si3Var.b;
                if (wi3Var2.h(rh3Var)) {
                    wi3Var2.a(keyEvent, false, false);
                } else {
                    pj3 pj3Var = wi3Var2.h;
                    qj3 qj3Var = rh3Var.a;
                    qj3Var.getClass();
                    pj3Var.getClass();
                    pj3Var.F(1, new aj3(pj3Var, (byte) 9), qj3Var, true);
                }
                si3Var.a = null;
                break;
            case 5:
                wi3 wi3Var3 = (wi3) obj3;
                sh3 sh3Var = (sh3) obj;
                if (!wi3Var3.i()) {
                    wi3Var3.t();
                    uv8.b(wi3Var3.t, sh3Var);
                    break;
                }
                break;
            case 6:
                Pair pair = (Pair) obj2;
                ((fl3) obj3).b.i.m(((Integer) pair.first).intValue(), (uk3) pair.second, (ke2) obj);
                break;
            case 7:
                Pair pair2 = (Pair) obj2;
                ((fl3) obj3).b.i.g(((Integer) pair2.first).intValue(), (uk3) pair2.second, (Exception) obj);
                break;
            case 8:
                MentionsAdapter.n((MentionsAdapter) obj3, (String) obj, (TLObject) obj2);
                break;
            case 9:
                MentionsAdapter.k((MentionsAdapter) obj3, (m33) obj, (ArrayList) obj2);
                break;
            case 10:
                hn3 hn3Var = (hn3) obj3;
                TLRPC.messages_Messages messages_messages = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                hn3Var.i = 0;
                if (!hn3Var.g) {
                    if (messages_messages instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = messages_messages;
                        ArrayList arrayList = messages_messages2.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            if (hn3Var.n < 0) {
                                hn3Var.n = Math.max(messages_messages2.count, arrayList.size());
                            }
                            hn3Var.o = arrayList.size() + hn3Var.o;
                            ArrayList<Integer> arrayList2 = new ArrayList<>();
                            int i3 = Integer.MAX_VALUE;
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
                                if (message != null && (i2 = message.id) > 0) {
                                    i3 = Math.min(i3, i2);
                                    if (message.out) {
                                        arrayList2.add(Integer.valueOf(message.id));
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                hn3Var.e = arrayList2.size() + hn3Var.e;
                                MessagesController.getInstance(hn3Var.a).deleteMessages(arrayList2, null, null, hn3Var.j, 0, true, 0);
                            }
                            ln3 ln3Var = hn3Var.c;
                            int i5 = hn3Var.d;
                            int size = hn3Var.b.size();
                            int i6 = hn3Var.e;
                            int d = hn3Var.d();
                            AlertDialog alertDialog = ln3Var.b;
                            if (alertDialog != null) {
                                alertDialog.setMessage(mn3.b(i5, size, i6));
                                ln3Var.b.setProgress(d);
                            }
                            if (i3 == Integer.MAX_VALUE || ((i = hn3Var.l) != 0 && i3 >= i)) {
                                hn3Var.c();
                                break;
                            } else {
                                hn3Var.l = i3;
                                hn3Var.b();
                                break;
                            }
                        } else {
                            hn3Var.c();
                            break;
                        }
                    } else if (hn3Var.m) {
                        hn3Var.m = false;
                        hn3Var.n = -1;
                        hn3Var.o = 0;
                        hn3Var.b();
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder("MessageCleanup: loading ");
                        sb.append(hn3Var.j);
                        sb.append(" failed: ");
                        sb.append(tL_error == null ? "empty response" : tL_error.text);
                        FileLog.e(sb.toString());
                        hn3Var.f++;
                        hn3Var.c();
                        break;
                    }
                }
                break;
            case 11:
                MessagePrivateSeenView.j((TLObject) obj, (TLRPC.TL_error) obj2, (MessagePrivateSeenView) obj3);
                break;
            case 12:
                ((MessagesController) obj3).lambda$requestIsUserContactBlocked$518((TLObject) obj2, (ArrayList) obj);
                break;
            case 13:
                ((MessagesController) obj3).lambda$processMessageIDUpdate$394((long[]) obj2, (TL_update.TL_updateMessageID) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((MessagesController) obj3).lambda$didReceivedNotification$56((Theme.ThemeInfo) obj2, (Theme.ThemeAccent) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                MessagesController.lambda$openByUserName$482((AlertDialog[]) obj3, (boolean[]) obj2, (BaseFragment) obj);
                break;
            case 16:
                ((MessagesController) obj3).lambda$processDialogsUpdateRead$237((LongSparseIntArray) obj2, (LongSparseIntArray) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((MessagesController) obj3).lambda$setUserAdminRole$115((TLRPC$TL_channels_editAdmin) obj2, (cr3) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) obj3).lambda$setUserAdminRole$120((TLRPC$TL_messages_editChatAdmin) obj2, (dr3) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesController) obj3).lambda$addUserToChat$324((TLRPC.Updates) obj2, (Runnable) obj);
                break;
            case 20:
                ((MessagesController) obj3).lambda$getChannelDifference$360((ArrayList) obj2, (TLRPC.updates_ChannelDifference) obj);
                break;
            case 21:
                ((MessagesController) obj3).lambda$getDifference$371((ArrayList) obj2, (TLRPC.updates_Difference) obj);
                break;
            case 22:
                ((MessagesController) obj3).lambda$addUsersToChat$311((TLRPC.Chat) obj2, (TLRPC$TL_messages_invitedUsers) obj);
                break;
            case 23:
                ((MessagesController) obj3).lambda$updateChatAbout$303((TLRPC.ChatFull) obj2, (String) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                MessagesController.SavedMusicList.a((MessagesController.SavedMusicList) obj3, (TLObject) obj2, (ArrayList) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MessagesStorage) obj3).lambda$getNewTask$131((m33) obj2, (m33) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MessagesStorage) obj3).lambda$applyPhoneBookUpdates$169((String) obj, (String) obj2);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((MessagesStorage) obj3).lambda$saveBotCache$146((TLObject) obj2, (String) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesStorage) obj3).lambda$replaceMessageIfExists$253((MessageObject) obj2, (ArrayList) obj);
                break;
            default:
                NewContactBottomSheet.u0((NewContactBottomSheet) obj3, (TLRPC$TL_contact) obj2, (k72) obj);
                break;
        }
    }

    public /* synthetic */ mc3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
