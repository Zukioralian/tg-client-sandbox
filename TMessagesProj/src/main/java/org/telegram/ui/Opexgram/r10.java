package org.telegram.ui.Opexgram;
import org.telegram.messenger.ChatObject;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ChatObject.Call.OnParticipantsLoad;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.CreateRtmpStreamBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Dictation.DictationAi;
import org.telegram.ui.Dictation.DictationController;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class r10 implements TwoStepVerificationActivity.TwoStepVerificationActivityDelegate, AlertDialog.OnButtonClickListener, lx2, DictationAi.Result, NativeLifecycleLock.NativePointerCallable, m74, RecyclerListView.OnItemClickListenerExtended, li5, xb6, ChatObject.Call.OnParticipantsLoad {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r10(long j, String str, h94 h94Var) {
        this.a = (byte) 7;
        this.b = j;
        this.c = str;
        this.d = h94Var;
    }

    @Override
    public final void onLoad(ArrayList<Long> arrayList) {
        VoIPService.j1((VoIPService) this.c, this.b, (int[]) this.d, arrayList);
    }

    @Override // li5
    public final Object apply(Object obj) {
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((r03) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.b;
            if (z) {
                sQLiteDatabase.execSQL(yz4.i(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // xb6
    public final Object b() {
        bp0 bp0Var = (bp0) this.c;
        zr zrVar = (zr) this.d;
        ni5 ni5Var = (ni5) bp0Var.c;
        long f = ((pu0) bp0Var.g).f() + this.b;
        ni5Var.getClass();
        ni5Var.c(new pk0(f, zrVar));
        return null;
    }

    public final Object call(long j) {
        return MediaStream.c((MediaStream) this.c, this.b, (AudioTrack) this.d, j);
    }

    @Override // m74
    public final void d(String str, String str2) {
        String str3 = (String) this.c;
        h94 h94Var = (h94) this.d;
        if (!TextUtils.isEmpty(str)) {
            d94.a = this.b;
            d94.b = str3;
            d94.c = str;
        }
        h94Var.b(str, str2);
    }

    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        BotStarsActivity.B((BotStarsActivity) this.c, this.b, (TwoStepVerificationActivity) this.d, inputCheckPasswordSRP);
    }

    public final void done(String str, TLRPC.TL_error tL_error) {
        DictationController.K((DictationController) this.c, this.b, (Utilities.Callback) this.d, str, tL_error);
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void invoke(Object obj) {
        ((xc) obj).onRenderedFirstFrame((wc) this.c, this.d, this.b);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 1:
                CreateRtmpStreamBottomSheet.v0((CreateRtmpStreamBottomSheet) obj2, (ButtonWithCounterView) obj, this.b, alertDialog, i);
                break;
            case 2:
            case 3:
            default:
                StarGiftSheet.q3((StarGiftSheet) obj2, (TL_stars.InputSavedStarGift) obj, this.b, alertDialog, i);
                break;
            case 4:
                GramEarningsWithdraw.p((BaseFragment) obj2, this.b, (Utilities.Callback2) obj, alertDialog, i);
                break;
            case 5:
                GroupCallActivity.w1((GroupCallActivity) obj2, (TLRPC.User) obj, this.b, alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        ProfileActivity.g1((ProfileActivity) this.c, (Context) this.d, this.b, view, i, f, f2);
    }

    public /* synthetic */ r10(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    public /* synthetic */ r10(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
