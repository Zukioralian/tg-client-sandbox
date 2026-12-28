package org.telegram.ui.Opexgram;
import org.telegram.messenger.IMapsProvider;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.IMapsProvider.ICallableMethod;
import org.telegram.messenger.IMapsProvider.ITouchInterceptor;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messageEmpty;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_takeout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AvatarConstructorFragment;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;
import org.telegram.ui.Components.RecyclerAnimationScrollHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.utils.code.highlight.CodeHighlighting;
import org.telegram.utils.code.highlight.PrismaHighlightingService;
import org.telegram.utils.glass.GlassEngine;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

public final /* synthetic */ class ub0 implements AlertDialog.OnButtonClickListener, RecyclerListView.OnItemLongClickListener, AlertsCreator.ScheduleDatePickerDelegate, MessagesController.ErrorDelegate, LanguageDetector.ExceptionCallback, RecyclerAnimationScrollHelper.ScrollListener, ResultCallback, IMapsProvider.ITouchInterceptor, AvatarConstructorFragment.Delegate, RecyclerListView.OnItemClickListenerExtended, ChatAttachAlertAudioLayout.AudioSelectDelegate, MessagesStorage.LongCallback, eo0, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate, ActionBarPopupWindow.onSizeChangedListener, PrismaHighlightingService.Callback, jy0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ub0(String str, zx0 zx0Var) {
        this.a = (byte) 28;
        this.c = str;
        this.b = zx0Var;
    }

    @Override
    public final void onDone(AvatarConstructorFragment.BackgroundGradient gradient, long documentId,
                             TLRPC.Document document, AvatarConstructorFragment.PreviewView previewView) {
        ChatAttachAlertPhotoLayout.s((ChatAttachAlertPhotoLayout) this.b, (AvatarConstructorFragment) this.c,
                gradient, documentId, document, previewView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021c A[Catch: all -> 0x02f9, TryCatch #1 {all -> 0x02f9, blocks: (B:96:0x01a6, B:98:0x01bd, B:100:0x01c7, B:102:0x01cd, B:105:0x01e5, B:106:0x01e9, B:108:0x01ef, B:111:0x01f7, B:114:0x01fb, B:117:0x0209, B:126:0x020d, B:132:0x021c, B:133:0x022a, B:135:0x0230, B:137:0x0235, B:139:0x023b, B:141:0x0244, B:143:0x024a, B:146:0x0254, B:148:0x026b, B:154:0x028e, B:158:0x0299, B:163:0x02a2, B:164:0x02a6, B:166:0x0283, B:171:0x02a7, B:173:0x02af, B:175:0x02bb, B:177:0x02bf, B:179:0x02c5, B:181:0x02d0, B:183:0x02d4, B:184:0x02de, B:186:0x02ec, B:188:0x02f1, B:157:0x0295), top: B:95:0x01a6, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0230 A[Catch: all -> 0x02f9, TryCatch #1 {all -> 0x02f9, blocks: (B:96:0x01a6, B:98:0x01bd, B:100:0x01c7, B:102:0x01cd, B:105:0x01e5, B:106:0x01e9, B:108:0x01ef, B:111:0x01f7, B:114:0x01fb, B:117:0x0209, B:126:0x020d, B:132:0x021c, B:133:0x022a, B:135:0x0230, B:137:0x0235, B:139:0x023b, B:141:0x0244, B:143:0x024a, B:146:0x0254, B:148:0x026b, B:154:0x028e, B:158:0x0299, B:163:0x02a2, B:164:0x02a6, B:166:0x0283, B:171:0x02a7, B:173:0x02af, B:175:0x02bb, B:177:0x02bf, B:179:0x02c5, B:181:0x02d0, B:183:0x02d4, B:184:0x02de, B:186:0x02ec, B:188:0x02f1, B:157:0x0295), top: B:95:0x01a6, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0235 A[Catch: all -> 0x02f9, TryCatch #1 {all -> 0x02f9, blocks: (B:96:0x01a6, B:98:0x01bd, B:100:0x01c7, B:102:0x01cd, B:105:0x01e5, B:106:0x01e9, B:108:0x01ef, B:111:0x01f7, B:114:0x01fb, B:117:0x0209, B:126:0x020d, B:132:0x021c, B:133:0x022a, B:135:0x0230, B:137:0x0235, B:139:0x023b, B:141:0x0244, B:143:0x024a, B:146:0x0254, B:148:0x026b, B:154:0x028e, B:158:0x0299, B:163:0x02a2, B:164:0x02a6, B:166:0x0283, B:171:0x02a7, B:173:0x02af, B:175:0x02bb, B:177:0x02bf, B:179:0x02c5, B:181:0x02d0, B:183:0x02d4, B:184:0x02de, B:186:0x02ec, B:188:0x02f1, B:157:0x0295), top: B:95:0x01a6, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int size;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        String str2;
        String str3;
        String publicUsername;
        byte b = 0;
        int i2 = 0;
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                fo0 fo0Var = (fo0) this.b;
                qo0 qo0Var = (qo0) this.c;
                if (tLObject instanceof TL_takeout.account_takeout) {
                    long j = ((TL_takeout.account_takeout) tLObject).id;
                    fo0Var.d = j;
                    df4.b().edit().putLong("takeout_id", j).putLong("takeout_granted_at", System.currentTimeMillis()).apply();
                    df4.b().edit().putInt("takeout_available_at", 0).apply();
                    qo0Var.a.a();
                    return;
                }
                fo0Var.getClass();
                int parseInitDelay = TL_takeout.parseInitDelay(tL_error);
                if (parseInitDelay <= 0) {
                    StringBuilder sb = new StringBuilder("ChatExport: initTakeoutSession failed: ");
                    sb.append(tL_error != null ? tL_error.text : "no response");
                    sb.append(", exporting without it");
                    FileLog.e(sb.toString());
                    qo0Var.a.a();
                    return;
                }
                int currentTimeMillis = ((int) (System.currentTimeMillis() / 1000)) + parseInitDelay;
                df4.b().edit().putInt("takeout_available_at", currentTimeMillis).apply();
                mt6 mt6Var = qo0Var.a.d;
                mt6Var.getClass();
                AndroidUtilities.runOnUIThread(new ho0(mt6Var, b));
                uo0 uo0Var = qo0Var.a;
                to0 to0Var = new to0(7, uo0Var, null, null, 0L, currentTimeMillis);
                uo0Var.G = to0Var;
                AndroidUtilities.runOnUIThread(new tk0(uo0Var, to0Var, (byte) 18));
                return;
            case 20:
                fo0 fo0Var2 = (fo0) this.b;
                ro0 ro0Var = (ro0) this.c;
                if (fo0Var2.f) {
                    return;
                }
                if (tL_error != null || !(tLObject instanceof TLRPC.messages_Messages)) {
                    if (ro0Var.c.D) {
                        return;
                    }
                    uo0 uo0Var2 = ro0Var.c;
                    if (uo0Var2.p || ro0Var.a != uo0Var2.q) {
                        return;
                    }
                    uo0Var2.p = true;
                    if (tL_error == null || (str = tL_error.text) == null || !str.contains("TAKEOUT_INVALID")) {
                        ro0Var.c.e((tL_error == null || TextUtils.isEmpty(tL_error.text)) ? LocaleController.getString(R.string.OpexgramExportErrorUnknown) : tL_error.text);
                        return;
                    }
                    FileLog.e("ChatExport: stored takeout session rejected, continuing without it");
                    df4.a();
                    uo0 uo0Var3 = ro0Var.c;
                    uo0Var3.e.d = 0L;
                    uo0Var3.j();
                    return;
                }
                TLRPC.messages_Messages tL_messages_messagesSlice = (TLRPC.messages_Messages) tLObject;
                ArrayList arrayList = new ArrayList(((TLRPC.messages_Messages) tL_messages_messagesSlice).messages);
                Collections.reverse(arrayList);
                if (tL_messages_messagesSlice instanceof TLRPC.TL_messages_messagesSlice) {
                    size = ((TLRPC.messages_Messages) tL_messages_messagesSlice).count;
                } else if (tL_messages_messagesSlice instanceof TLRPC.TL_messages_channelMessages) {
                    size = ((TLRPC.messages_Messages) ((TLRPC.TL_messages_channelMessages) tL_messages_messagesSlice)).count;
                } else {
                    ArrayList arrayList2 = ((TLRPC.messages_Messages) tL_messages_messagesSlice).messages;
                    size = arrayList2 != null ? arrayList2.size() : 0;
                }
                ArrayList arrayList3 = ((TLRPC.messages_Messages) tL_messages_messagesSlice).users;
                ArrayList arrayList4 = ((TLRPC.messages_Messages) tL_messages_messagesSlice).chats;
                if (ro0Var.c.D) {
                    return;
                }
                uo0 uo0Var4 = ro0Var.c;
                if (uo0Var4.p || ro0Var.a != uo0Var4.q) {
                    return;
                }
                if (uo0Var4.u == 0 && size > 0) {
                    int i3 = uo0Var4.b.d;
                    if (i3 > 0) {
                        size = Math.min(size, i3);
                    }
                    uo0Var4.u = size;
                }
                xp0 xp0Var = ro0Var.c.f;
                xp0Var.getClass();
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = arrayList3.get(i4);
                        i4++;
                        TLRPC.User user = (TLRPC.User) obj;
                        if (user != null) {
                            wp0 wp0Var = new wp0();
                            long j2 = user.id;
                            wp0Var.a = j2;
                            wp0Var.b = true;
                            if (!user.self) {
                                long j3 = xp0Var.b;
                                if (j3 == 0 || j2 != j3) {
                                    z3 = false;
                                    wp0Var.c = z3;
                                    str2 = user.first_name;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    wp0Var.d = str2;
                                    str3 = user.last_name;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    wp0Var.e = str3;
                                    publicUsername = UserObject.getPublicUsername(user);
                                    if (publicUsername == null) {
                                        publicUsername = "";
                                    }
                                    wp0Var.g = publicUsername;
                                    jp0.j(user.id);
                                    xp0Var.a.put(Long.valueOf(user.id), wp0Var);
                                }
                            }
                            z3 = true;
                            wp0Var.c = z3;
                            str2 = user.first_name;
                            if (str2 == null) {
                            }
                            wp0Var.d = str2;
                            str3 = user.last_name;
                            if (str3 == null) {
                            }
                            wp0Var.e = str3;
                            publicUsername = UserObject.getPublicUsername(user);
                            if (publicUsername == null) {
                            }
                            wp0Var.g = publicUsername;
                            jp0.j(user.id);
                            xp0Var.a.put(Long.valueOf(user.id), wp0Var);
                        }
                    }
                }
                xp0 xp0Var2 = ro0Var.c.f;
                xp0Var2.getClass();
                if (arrayList4 != null) {
                    int size3 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = arrayList4.get(i5);
                        i5++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj2;
                        if (chat != null) {
                            wp0 wp0Var2 = new wp0();
                            wp0Var2.a = -chat.id;
                            wp0Var2.b = false;
                            String str4 = chat.title;
                            if (str4 == null) {
                                str4 = "";
                            }
                            wp0Var2.f = str4;
                            String publicUsername2 = ChatObject.getPublicUsername(chat);
                            if (publicUsername2 == null) {
                                publicUsername2 = "";
                            }
                            wp0Var2.g = publicUsername2;
                            jp0.j(chat.id);
                            xp0Var2.a.put(Long.valueOf(wp0Var2.a), wp0Var2);
                        }
                    }
                }
                ro0Var.c.n.set(ro0Var.b, arrayList);
                uo0 uo0Var5 = ro0Var.c;
                int i6 = uo0Var5.o - 1;
                uo0Var5.o = i6;
                if (i6 != 0 || uo0Var5.D) {
                    return;
                }
                try {
                    ArrayList arrayList5 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    int i7 = uo0Var5.m - 1;
                    ArrayList arrayList6 = uo0Var5.n;
                    int size4 = arrayList6.size();
                    boolean z4 = false;
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj3 = arrayList6.get(i8);
                        i8++;
                        List<TLRPC.Message> list = (List) obj3;
                        if (list != null && !list.isEmpty()) {
                            int i9 = ((TLRPC.Message) list.get(0)).id;
                            int i10 = ((TLRPC.Message) list.get(list.size() - 1)).id;
                            z4 = z4;
                            if (i9 <= i7) {
                                z4 = true;
                            }
                            for (TLRPC.Message message : list) {
                                if (message != null && !(message instanceof TLRPC.TL_messageEmpty)) {
                                    if (hashSet.add(Integer.valueOf(message.id))) {
                                        arrayList5.add(message);
                                    } else {
                                        z4 = true;
                                    }
                                }
                            }
                            if (list.size() >= 100) {
                                i7 = i10;
                                z4 = z4;
                            }
                        }
                        z = true;
                        z2 = z4;
                        if (z2) {
                            FileLog.e("ChatExport: prefetched batch was not continuous, falling back to sequential paging");
                            uo0Var5.r = true;
                        }
                        if (!arrayList5.isEmpty()) {
                            uo0Var5.d();
                            return;
                        }
                        int i11 = uo0Var5.b.d;
                        boolean z5 = z;
                        if (i11 > 0) {
                            int i12 = i11 - uo0Var5.t;
                            z5 = z;
                            if (arrayList5.size() >= i12) {
                                while (arrayList5.size() > i12) {
                                    arrayList5.remove(arrayList5.size() - 1);
                                }
                                z5 = true;
                            }
                        }
                        ArrayList arrayList7 = new ArrayList(arrayList5.size());
                        ArrayList arrayList8 = new ArrayList();
                        int i13 = uo0Var5.m;
                        int size5 = arrayList5.size();
                        int i14 = 0;
                        while (i14 < size5) {
                            Object obj4 = arrayList5.get(i14);
                            i14++;
                            TLRPC.Message message2 = (TLRPC.Message) obj4;
                            i13 = Math.max(i13, message2.id);
                            aq0 aq0Var = uo0Var5.b;
                            int i15 = message2.date;
                            int i16 = aq0Var.e;
                            if (!((i16 != 0 && i15 < i16) || ((i = aq0Var.f) != 0 && i15 >= i))) {
                                vp0 vp0Var = uo0Var5.g;
                                vp0Var.e = arrayList8;
                                vp0Var.f = message2;
                                try {
                                    cp0 e = vp0Var.e(message2);
                                    vp0Var.e = null;
                                    vp0Var.f = null;
                                    arrayList7.add(e);
                                } catch (Throwable th) {
                                    vp0Var.e = null;
                                    vp0Var.f = null;
                                    throw th;
                                }
                            }
                        }
                        ArrayList arrayList9 = uo0Var5.i;
                        int size6 = arrayList9.size();
                        while (b < size6) {
                            ((cq0) arrayList9.get(b)).d(arrayList7);
                            b++;
                        }
                        if (uo0Var5.h != null && !arrayList8.isEmpty()) {
                            sp0 sp0Var = uo0Var5.h;
                            sp0Var.getClass();
                            if (!arrayList8.isEmpty() && !sp0Var.z) {
                                sp0Var.h(new tk0(sp0Var, arrayList8, (byte) 19));
                            }
                        }
                        uo0Var5.t += arrayList5.size();
                        uo0Var5.h(1);
                        if (z5) {
                            uo0Var5.d();
                            return;
                        } else {
                            uo0Var5.m = i13 + 1;
                            uo0Var5.j();
                            return;
                        }
                    }
                    z = false;
                    z2 = z4;
                    if (z2) {
                    }
                    if (!arrayList5.isEmpty()) {
                    }
                } catch (Throwable th2) {
                    FileLog.e("ChatExport: writing a page failed", th2);
                    uo0Var5.e(uo0.i(th2));
                    return;
                }
                break;
            default:
                fo0 fo0Var3 = (fo0) this.b;
                po0 po0Var = (po0) this.c;
                if (fo0Var3.f) {
                    return;
                }
                if (tLObject instanceof TLRPC.messages_Messages) {
                    ArrayList arrayList10 = ((TLRPC.messages_Messages) tLObject).messages;
                    if (arrayList10 != null && !arrayList10.isEmpty()) {
                        i2 = ((TLRPC.Message) arrayList10.get(arrayList10.size() - 1)).id;
                    }
                } else if (tL_error != null) {
                    FileLog.e("ChatExport: resolving the first message failed: " + tL_error.text);
                }
                uo0 uo0Var6 = po0Var.a;
                if (uo0Var6.D) {
                    return;
                }
                if (i2 > 0) {
                    uo0Var6.m = i2;
                }
                uo0Var6.s = System.currentTimeMillis();
                uo0Var6.h(1);
                uo0Var6.j();
                return;
        }
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        String str = (String) this.c;
        zx0 zx0Var = (zx0) this.b;
        try {
            Trace.beginSection(str);
            return zx0Var.f.b(ir5Var);
        } finally {
            Trace.endSection();
        }
    }

    public final void complete(PrismaHighlightingService.Result result) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                CodeHighlighting.a((Spannable) obj2, (Runnable) obj, result);
                break;
            default:
                CodeHighlighting.b((SpannableString) obj2, (Utilities.Callback) obj, result);
                break;
        }
    }

    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        ChatRightsEditActivity.x((ChatRightsEditActivity) this.b, (TwoStepVerificationActivity) this.c, inputCheckPasswordSRP);
    }

    public final void didSelectAudio(ArrayList arrayList, CharSequence charSequence, boolean z, int i, int i2, long j, boolean z2, long j2) {
        ChatAttachAlertPollLayout.s((Utilities.Callback) this.b, (ChatAttachAlert) this.c, arrayList, charSequence, z, i, i2, j, z2, j2);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                ChatActivity.g((ChatActivity) obj2, (Uri) obj, z, i, i2);
                break;
            case 6:
                ChatActivity.N7((ChatActivity) obj2, (String) obj, z, i, i2);
                break;
            case 11:
                ChatAttachAlertLocationLayout.d((ChatAttachAlertLocationLayout) obj2, (TLRPC.TL_messageMediaVenue) obj, z, i, i2);
                break;
            case 12:
                ChatAttachAlertLocationLayout.k((ChatAttachAlertLocationLayout) obj2, obj, z, i, i2);
                break;
            default:
                ChatAttachAlertPollLayout.B((ChatAttachAlertPollLayout) obj2, (View) obj, z, i, i2);
                break;
        }
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ChannelAdminLogActivity.D((ChannelAdminLogActivity) obj2, (String) obj, alertDialog, i);
                break;
            case 2:
                ChannelAffiliateProgramsFragment.A((ChannelAffiliateProgramsFragment) obj2, (TL_payments.connectedBotStarRef) obj, alertDialog, i);
                break;
            case 3:
                ChannelCreateActivity.l((ChannelCreateActivity) obj2, (TLRPC.Chat) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ChatEditTypeActivity.s((ChatEditTypeActivity) obj2, (TLRPC.Chat) obj, alertDialog, i);
                break;
            case 22:
                boolean[] zArr = (boolean[]) obj2;
                uo0 uo0Var = (uo0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    uo0Var.b();
                    break;
                }
                break;
            default:
                ContactAddActivity.o((ContactAddActivity) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ChatActivity.ThemeDelegate.h((ChatActivity.ThemeDelegate) this.b, (MotionBackgroundDrawable) this.c, (Pair) obj);
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // org.telegram.messenger.IMapsProvider.ITouchInterceptor
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent, IMapsProvider.ICallableMethod iMapsProvider$ICallableMethod) {
        return ChatAttachAlertLocationLayout.z((ChatAttachAlertLocationLayout) this.b, (Theme.ResourcesProvider) this.c, motionEvent, iMapsProvider$ICallableMethod);
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        ChatAttachAlertPhotoLayout.D((ChatAttachAlertPhotoLayout) this.b, (Theme.ResourcesProvider) this.c, view, i, f, f2);
    }

    public final void onScroll() {
        ChatActivity.q((ChatActivity) this.b, (GlassEngine) this.c);
    }

    public final void onSizeChanged() {
        ChatScrimPopupContainerLayout.b((ChatScrimPopupContainerLayout) this.b, (ActionBarPopupWindow.ActionBarPopupWindowLayout) this.c);
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ChatEditActivity.e0((ChatEditActivity) obj2, (AlertDialog) obj, j);
                break;
            default:
                ChatLinkActivity.r((ChatLinkActivity) obj2, (BaseFragment) obj, j);
                break;
        }
    }

    public /* synthetic */ ub0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public final boolean onItemClick(View view, int i) {
        return ChannelAffiliateProgramsFragment.K((ChannelAffiliateProgramsFragment) this.b, (Context) this.c, view, i);
    }

    @Override // org.telegram.messenger.LanguageDetector.ExceptionCallback
    public final void run(Exception exc) {
        ChatActivity.U7((AtomicBoolean) this.b, (AtomicReference) this.c, exc);
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        return ChatActivity.w0((ChatActivity) this.b, (Context) this.c, tL_error);
    }
}
