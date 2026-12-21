package org.telegram.ui.Opexgram;
import android.content.ClipData;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.FileUploadOperation;
import org.telegram.messenger.FirebasePhoneNumberVerificationHelper;
import org.telegram.messenger.voip.render.VoIPGlGenericDrawer;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Cells.HintDialogCell;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.GigagroupConvertAlert;
import org.telegram.ui.Components.InviteMembersBottomSheet;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.FilterChatlistActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Gifts.GiftMessageBottomSheet;
import org.telegram.ui.Gifts.GiftMessageDrawable;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.GroupInviteActivity;
import org.telegram.ui.Stories.recorder.GalleryListView;
import org.telegram.utils.glass.GlassEngine;
import org.telegram.utils.recorder.round.RoundVideoSession;

public final /* synthetic */ class rr1 implements lx2, PasscodeView.PasscodeViewDelegate, ma1, WriteToSocketDelegate, ActionBarPopupWindow.OnDispatchKeyEventListener, RecyclerListView.IntReturnCallback, OnTokenCanceledListener, ow, AlertDialog.OnButtonClickListener, ic5, RecyclerListView.OnItemLongClickListener, OnSuccessListener, b54, gt1, GlassEngine.ThemedColorDelegate, Continuation, VoIPGlGenericDrawer.TextureCallback, SearchAdapterHelper.SearchAdapterHelperDelegate, CheckBoxBase.ProgressDelegate, q81, gl2, RoundVideoSession.ScreenFlashController {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gl2
    public final boolean a(jl2 jl2Var, int i, Bundle bundle) {
        y11 y11Var;
        dg dgVar = (dg) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                jl2Var.a.f();
                Parcelable parcelable = (Parcelable) jl2Var.a.l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        il2 il2Var = jl2Var.a;
        ClipData clipData = new ClipData(il2Var.getDescription(), new ClipData.Item(il2Var.a()));
        if (i2 >= 31) {
            y11Var = new x11(clipData, 2);
        } else {
            z11 z11Var = new z11();
            z11Var.b = clipData;
            z11Var.c = (byte) 2;
            y11Var = z11Var;
        }
        y11Var.c(il2Var.g());
        y11Var.setExtras(bundle);
        return mw6.j(dgVar, y11Var.build()) == null;
    }

    @Override // ma1
    public final void b(na1 na1Var) {
        ((FfmpegAudioDecoder) this.b).o((SimpleDecoderOutputBuffer) na1Var);
    }

    @Override // ow
    public final long c(long j) {
        return et6.j((j * r8.e) / 1000000, 0L, ((jy1) this.b).j - 1);
    }

    public final boolean canApplySearchResults(int i) {
        return true;
    }

    @Override // q81
    public final s81 createDataSource() {
        return ((q81) ((vg5) this.b).b).createDataSource();
    }

    @Override // ic5
    public final void d(long j, sr4 sr4Var) {
        ey7.a(j, sr4Var, ((k32) this.b).K);
    }

    public final void didAcceptedPassword(PasscodeView passcodeView) {
        ExternalActionActivity.f((ExternalActionActivity) this.b, passcodeView);
    }

    public final void e(Bitmap bitmap, int i) {
        GroupCallMiniTextureView.c((GroupCallMiniTextureView) this.b, bitmap, i);
    }

    public final m33 getExcludeCallParticipants() {
        return null;
    }

    public final m33 getExcludeUsers() {
        return null;
    }

    public final int getThemedColor() {
        return GiftRecipientSheet.p0((GiftRecipientSheet) this.b);
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((xx4) obj).u((n61) obj2);
                break;
            case 1:
                ((xx4) obj).x(((sr1) obj2).a.Q);
                break;
            case 2:
                ((xx4) obj).D((tu3) obj2);
                break;
            default:
                ((xx4) obj).A((gb5) obj2);
                break;
        }
    }

    @Override // b54
    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        return GiftMessageBottomSheet.o0((GiftMessageBottomSheet) this.b, view, l77Var);
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        FirebasePhoneNumberVerificationHelper.lambda$loginViaFirebasePhoneNumberVerification$2((Runnable[]) this.b);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                FolderBottomSheet.A0((a4) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                GigagroupConvertAlert.k0((GigagroupConvertAlert) obj, alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                GroupInviteActivity.g((GroupInviteActivity) obj, alertDialog, i);
                break;
            default:
                InviteMembersBottomSheet.r0((InviteMembersBottomSheet) obj, alertDialog, i);
                break;
        }
    }

    public final void onDataSetChanged(int i) {
        GroupCreateActivity.GroupCreateAdapter.d((GroupCreateActivity.GroupCreateAdapter) this.b, i);
    }

    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        FilterChatlistActivity.InviteLinkCell.j((FilterChatlistActivity.InviteLinkCell) this.b, keyEvent);
    }

    @Override // gt1
    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    @Override // gt1
    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        GiftMessageDrawable.a((GiftMessageDrawable) this.b, i, f, f2, ht1Var);
    }

    public final boolean onItemClick(View view, int i) {
        return GalleryListView.d((GalleryListView) this.b, view, i);
    }

    public final void onSetHashtags(ArrayList arrayList, HashMap hashMap) {
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((h41) this.b).invoke(obj);
    }

    public final int run() {
        return FiltersSetupActivity.e((FiltersSetupActivity) this.b);
    }

    public final void setProgress(float f) {
        HintDialogCell.b((HintDialogCell) this.b, f);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        wv0 wv0Var = (wv0) this.b;
        wv0Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((ox1) ((px1) wv0Var.c)).c.G().delete();
        return wv0Var.l();
    }

    @Override // org.telegram.tgnet.WriteToSocketDelegate
    /* renamed from: run, reason: collision with other method in class */
    public final void mo73run() {
        ((FileUploadOperation) this.b).lambda$startUploadRequest$8();
    }
}
