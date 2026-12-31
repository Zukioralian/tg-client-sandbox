package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.navigation.model.Maneuver;
import androidx.car.app.serialization.Bundleable;
import androidx.car.app.serialization.BundlerException;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Cells.SharedPhotoVideoCell2;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationModels;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesListPlaceProvider;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.RichEditor;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;

public final /* synthetic */ class pi1 implements DictationModels.Progress, SuccessContinuation, RecyclerListView.OnItemClickListenerExtended, AlertDialog.OnButtonClickListener, m01, MessagesController.NewMessageCallback, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable, xb5, ChatAttachAlertLocationLayout.LocationActivityDelegate, li5, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate, DialogsActivity.DialogsActivityDelegate, StoryViewer.HolderDrawAbove {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pi1(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.b = str;
        this.d = obj2;
    }

    public final boolean a(TLRPC.Message message) {
        return PaymentFormActivity.A((PaymentFormActivity) this.b, (INavigationLayout) this.c, (Activity) this.d, message);
    }

    @Override // MessagesController.NewMessageCallback
    public final boolean onMessageReceived(TLRPC.Message message) {
        return a(message);
    }

    @Override // m01
    public final void accept(Object obj) {
        gg ggVar = (gg) this.b;
        ((zk3) obj).i(ggVar.b, (uk3) this.c, (de3) this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // li5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        Throwable th = null;
        long insert;
        Cursor cursor;
        ni5 ni5Var;
        r03 r03Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        r03 r03Var2 = r03.CACHE_FULL;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 23:
                ni5 ni5Var2 = (ni5) obj4;
                hr hrVar = (hr) obj3;
                hp1 hp1Var = hrVar.c;
                String str = hrVar.a;
                zr zrVar = (zr) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = ni5Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * ni5Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ir irVar = ni5Var2.d;
                if (simpleQueryForLong >= irVar.a) {
                    ni5Var2.e(1L, r03Var2, str);
                    return -1L;
                }
                Long b2 = ni5.b(sQLiteDatabase, zrVar);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", zrVar.a);
                    contentValues.put("priority", Integer.valueOf(p05.a(zrVar.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = zrVar.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = irVar.e;
                byte[] bArr2 = hp1Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(hrVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(hrVar.e));
                contentValues2.put("payload_encoding", hp1Var.a.a);
                contentValues2.put("code", hrVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr2.length / i8);
                    for (int i9 = 1; i9 <= ceil; i9++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : ((Map<?, ?>) Collections.unmodifiableMap(hrVar.f)).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ni5 ni5Var3 = (ni5) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                zr zrVar2 = (zr) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    ag agVar = new ag();
                    agVar.f = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        f67.j("Null transportName");
                        return null;
                    }
                    agVar.a = string;
                    agVar.d = Long.valueOf(cursor2.getLong(i5));
                    agVar.e = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        agVar.c = new hp1(string2 == null ? ni5.f : new lp1(string2), cursor2.getBlob(5));
                        ni5Var = ni5Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        lp1 lp1Var = string3 == null ? ni5.f : new lp1(string3);
                        Cursor query = ni5Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                i11 += blob.length;
                            }
                            byte[] bArr3 = new byte[i11];
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                ni5 ni5Var4 = ni5Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    ni5Var3 = ni5Var4;
                                } catch (Throwable th$1) {
                                    th = th$1;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            ni5Var = ni5Var3;
                            query.close();
                            agVar.c = new hp1(lp1Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        agVar.b = Integer.valueOf(cursor2.getInt(6));
                    }
                    arrayList.add(new rr(j, zrVar2, agVar.d()));
                    ni5Var3 = ni5Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                ni5 ni5Var5 = (ni5) obj4;
                HashMap hashMap = (HashMap) obj3;
                ir5 ir5Var = (ir5) obj2;
                ArrayList arrayList3 = (ArrayList) ir5Var.d;
                Cursor cursor3 = (Cursor) obj;
                ni5Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    r03 r03Var3 = r03.REASON_UNKNOWN;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            r03Var3 = r03.MESSAGE_TOO_OLD;
                        } else if (i14 == 2) {
                            r03Var = r03Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new s03(j2, r03Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            r03Var3 = r03.PAYLOAD_TOO_BIG;
                        } else if (i14 == i3) {
                            r03Var3 = r03.MAX_RETRIES_REACHED;
                        } else if (i14 == i2) {
                            r03Var3 = r03.INVALID_PAYLOD;
                        } else if (i14 == i) {
                            r03Var3 = r03.SERVER_ERROR;
                        } else {
                            yt8.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    r03Var = r03Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new s03(j22, r03Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : ((Map<?, ?>) hashMap).entrySet()) {
                    int i15 = u03.c;
                    arrayList3.add(new u03((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long f = ni5Var5.b.f();
                SQLiteDatabase a = ni5Var5.a();
                a.beginTransaction();
                try {
                    Cursor rawQuery = a.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        fg6 fg6Var = new fg6(rawQuery.getLong(0), f);
                        rawQuery.close();
                        a.setTransactionSuccessful();
                        a.endTransaction();
                        ir5Var.c = fg6Var;
                        ir5Var.e = new b82(new y66(ni5Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * ni5Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ir.f.a));
                        ir5Var.b = (String) ni5Var5.e.get();
                        return new ju0((fg6) ir5Var.c, Collections.unmodifiableList(arrayList3), (b82) ir5Var.e, (String) ir5Var.b);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a.endTransaction();
                    throw th4;
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:

        if (r2.getDialogId() != r9.getDialogId()) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str, String str2) {
        ChatActivity chatActivity;
        eh4 eh4Var = (eh4) this.b;
        g70 g70Var = (g70) this.c;
        MessageObject messageObject = (MessageObject) this.d;
        if (TextUtils.isEmpty(str)) {
            if (eh4Var != null) {
                eh4Var.c(true);
            }
            String string = LocaleController.getString(R.string.OpexgramAiSummaryFailed);
            if (TextUtils.isEmpty(str2)) {
                BulletinFactory.global().createSimpleBulletin(R.raw.error, string).show();
            } else {
                BulletinFactory.global().createSimpleBulletin(R.raw.error, string, str2).show();
            }
            g70Var.run((Object) null);
            return;
        }
        if (eh4Var != null) {
            org.telegram.ui.ActionBar.BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment instanceof ChatActivity
                    && ((ChatActivity) safeLastFragment).getDialogId() == messageObject.getDialogId()) {
                chatActivity = (ChatActivity) safeLastFragment;
            } else {
                chatActivity = null;
            }
            eh4Var.b(0, chatActivity != null ? chatActivity.findCell(messageObject.getId(), true) : null);
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        String trim = str.trim();
        String l = p74.l();
        if (TextUtils.isEmpty(l)) {
            tL_textWithEntities.text = trim;
        } else {
            String formatString = LocaleController.formatString(R.string.OpexgramAiSummaryBy, l);
            TLRPC.TL_messageEntityItalic tL_messageEntityItalic = new TLRPC.TL_messageEntityItalic();
            ((TLRPC.MessageEntity) tL_messageEntityItalic).offset = trim.length() + 2;
            ((TLRPC.MessageEntity) tL_messageEntityItalic).length = formatString.length();
            tL_textWithEntities.text = trim + "\n\n" + formatString;
            tL_textWithEntities.entities.add(tL_messageEntityItalic);
        }
        g70Var.run(tL_textWithEntities);
    }

    public final Object call() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 11:
                return PeerConnection.W((PeerConnection) obj3, (String) obj2, (DataChannel.Init) obj);
            case 12:
            case 13:
            case 16:
            default:
                return PeerConnection.k((PeerConnection) obj3, (String) obj2, (String) obj);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return PeerConnection.u((PeerConnection) obj2, (MediaStreamTrack) obj3, (RtpTransceiver.RtpTransceiverInit) obj);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return PeerConnection.P((PeerConnection) obj2, (MediaStreamTrack) obj3, (StatsObserver) obj);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return PeerConnection.x((PeerConnection) obj2, (MediaStreamTrack) obj3, (List) obj);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return PeerConnection.d((PeerConnection) obj2, (MediaStreamTrack.MediaType) obj3, (RtpTransceiver.RtpTransceiverInit) obj);
        }
    }

    public final boolean canSelectStories() {
        return false;
    }

    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        SelectChatUserSheet.r0((SelectChatUserSheet) this.b, (TLRPC.User) this.c, (TwoStepVerificationActivity) this.d, inputCheckPasswordSRP);
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return StarGiftSheet.g1((StarGiftSheet) this.b, (TL_stars.TL_starGiftUnique) this.c, (DialogsActivity) this.d, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        RichEditor.p((RichEditor) this.b, (BlockRow) this.c, (ChatAttachAlert) this.d, messageMedia, i, z, i2, j);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void draw(Canvas canvas, RectF rectF, float f, boolean z) {
        StoriesListPlaceProvider.a((SharedPhotoVideoCell2) this.b, (RecyclerListView.FastScroll) this.c, (int[]) this.d, canvas, rectF, f, z);
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void on(long j, long j2) {
        DictationAsr.j((String) this.b, (DictationAsr.Model) this.c, (long[]) this.d, j, j2);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                LimitReachedBottomSheet.x0((LimitReachedBottomSheet) obj3, (ArrayList) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case 7:
                MentionsAdapter.f((MentionsAdapter) obj3, (boolean[]) obj2, (TLRPC.User) obj, alertDialog, i);
                break;
            case 8:
                NotificationsSettingsActivity.n((NotificationsSettingsActivity) obj3, (ArrayList) obj2, (ArrayList) obj, alertDialog, i);
                break;
            default:
                SharedMediaLayout.G((SharedMediaLayout) obj3, (StoriesController.BotPreviewsList) obj2, (ArrayList) obj, alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        GroupCallActivity.X0((GroupCallActivity) this.b, (Activity) this.c, (ChatObject.Call) this.d, view, i, f, f2);
    }

    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 12:
                PeerConnection.B(peerConnection, (RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                break;
            case 13:
                PeerConnection.i(peerConnection, (RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                break;
            default:
                PeerConnection.z(peerConnection, (IceCandidate) obj2, (AddIceObserver) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.c;
        String str = (String) this.b;
        bo boVar = (bo) this.d;
        String str2 = (String) obj;
        a76 c = FirebaseMessaging.c(firebaseMessaging.b);
        kx1 kx1Var = firebaseMessaging.a;
        kx1Var.a();
        String d = "[DEFAULT]".equals(kx1Var.b) ? "" : kx1Var.d();
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String b = bo.b(System.currentTimeMillis(), str2, a);
            if (b != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", b);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.g() || boVar == null || !str2.equals((String) boVar.b)) {
            kx1 kx1Var2 = firebaseMessaging.a;
            kx1Var2.a();
            String str3 = kx1Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    kx1Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean g = firebaseMessaging.d.g();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (g) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new ni3(firebaseMessaging.b, (byte) 2).B(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    public /* synthetic */ pi1(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.c = iOnDoneCallback;
        this.d = obj;
        this.b = str;
    }

    @Override // xb5
    /* renamed from: call, reason: collision with other method in class */
    public final void mo71call() {
        Bundleable e50Var;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
        switch (b) {
            case 20:
                String str = (String) obj;
                if (obj2 == null) {
                    e50Var = null;
                } else {
                    try {
                        e50Var = Bundleable.create(obj2);
                    } catch (BundlerException e) {
                        new pi1(iOnDoneCallback, e, str, (byte) 21).mo71call();
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(e50Var);
                break;
            default:
                String str2 = (String) obj;
                try {
iOnDoneCallback.onFailure(Bundleable.create(new FailureResponse((Exception) obj2)));
                    break;
                } catch (BundlerException e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    public /* synthetic */ pi1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public static vk asVk(final pi1 pi1Var) {
        return new vk() {
            @Override
            public hx2 apply(Object obj) {
                return pi1Var.applyHx2(obj);
            }
        };
    }

    public final hx2 applyHx2(Object obj) {
        byte b = this.a;
        byte b2 = 20;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 4:
                wi3 wi3Var = (wi3) obj4;
                Handler handler = wi3Var.l;
                s23 s23Var = new s23(wi3Var, (rh3) obj3, new mc3((Object) wi3Var, obj2, obj, (byte) 5));
                rr5 rr5Var = new rr5(0);
                String str = et6.a;
                gs5 gs5Var = new gs5();
                et6.X(handler, new h76(gs5Var, s23Var, rr5Var, b2));
                return gs5Var;
            default:
                wi3 wi3Var2 = (wi3) obj4;
                rh3 rh3Var = (rh3) obj3;
                Handler handler2 = wi3Var2.l;
                s23 s23Var2 = new s23(wi3Var2, rh3Var, new g33((Object) wi3Var2, obj2, (Object) rh3Var, obj, (byte) 11));
                rr5 rr5Var2 = new rr5(0);
                String str2 = et6.a;
                gs5 gs5Var2 = new gs5();
                et6.X(handler2, new h76(gs5Var2, s23Var2, rr5Var2, b2));
                return gs5Var2;
        }
    }
}
