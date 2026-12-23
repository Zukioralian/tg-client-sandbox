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
import androidx.collection.LongSparseArray;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.FileUploadOperation;
import org.telegram.messenger.voip.render.VoIPGlGenericDrawer;
import org.telegram.tgnet.WriteToSocketDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.InstantCameraView2;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Cells.HintDialogCell;
import org.telegram.ui.Components.CheckBoxBase;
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

public final /* synthetic */ class rr1 implements lx2, PasscodeView.PasscodeViewDelegate, ma1, ActionBarPopupWindow.OnDispatchKeyEventListener, RecyclerListView.IntReturnCallback, OnTokenCanceledListener, ow, AlertDialog.OnButtonClickListener, ic5, RecyclerListView.OnItemLongClickListener, OnSuccessListener, b54, gt1, GlassEngine.ThemedColorDelegate, Continuation, VoIPGlGenericDrawer.TextureCallback, SearchAdapterHelper.SearchAdapterHelperDelegate, CheckBoxBase.ProgressDelegate, q81, gl2, RoundVideoSession.ScreenFlashController {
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
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
            Parcelable parcelable = (Parcelable) jl2Var.a.l();
            bundle = bundle == null ? new Bundle() : new Bundle(bundle);
            bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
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
        jy1 stream = (jy1) this.b;
        return et6.j((j * stream.e) / 1000000, 0L, stream.j - 1);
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
        ((ExternalActionActivity) this.b).onPasscodeAccepted(passcodeView);
    }

    @Override
    public final void run(Bitmap bitmap, int i) {
        ((GroupCallMiniTextureView) this.b).onThumbnailCaptured(bitmap, i);
    }

    public final LongSparseArray<TLRPC.GroupCallParticipant> getExcludeCallParticipants() {
        return null;
    }

    public final LongSparseArray<TLRPC.User> getExcludeUsers() {
        return null;
    }

    public final int getThemedColor() {
        return ((GiftRecipientSheet) this.b).getGlassBackgroundColor();
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0: {
                n61 value = (n61) obj2;
                ((xx4) obj).u(value);
                break;
            }
            case 1: {
                sr1 value = (sr1) obj2;
                xx4 target = (xx4) obj;
                target.x(value.a.Q);
                break;
            }
            case 2: {
                tu3 value = (tu3) obj2;
                ((xx4) obj).D(value);
                break;
            }
            default: {
                gb5 value = (gb5) obj2;
                ((xx4) obj).A(value);
                break;
            }
        }
    }

    @Override // b54
    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        return ((GiftMessageBottomSheet) this.b).onApplyWindowInsetsCompat(view, l77Var);
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        Runnable canceled = ((Runnable[]) this.b)[0];
        if (canceled != null) {
            canceled.run();
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((a4) obj).run();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((GigagroupConvertAlert) obj).onConversionConfirmed(alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((GroupInviteActivity) obj).onRevokeLinkConfirmed(alertDialog, i);
                break;
            default:
                ((InviteMembersBottomSheet) obj).onAddMembersConfirmed(alertDialog, i);
                break;
        }
    }

    public final void onDataSetChanged(int i) {
        ((GroupCreateActivity.GroupCreateAdapter) this.b).onSearchDataSetChanged(i);
    }

    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        ((FilterChatlistActivity.InviteLinkCell) this.b).onOptionsKeyEvent(keyEvent);
    }

    @Override // gt1
    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    @Override // gt1
    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        ((GiftMessageDrawable) this.b).invalidateSelf();
    }

    public final boolean onItemClick(View view, int i) {
        return ((GalleryListView) this.b).onGalleryItemLongClick(view, i);
    }

    public final void onSetHashtags(ArrayList arrayList, HashMap hashMap) {
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((h41) this.b).invoke(obj);
    }

    public final int run() {
        return ((FiltersSetupActivity) this.b).getFolderTagsPosition();
    }

    public final void setProgress(float f) {
        ((HintDialogCell) this.b).onSelectionProgressChanged(f);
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

    @Override
    public final void setScreenFlashEnabled(boolean enabled) {
        ((InstantCameraView2) this.b).setScreenFlashEnabled(enabled);
    }

    public static final class UploadCallback implements WriteToSocketDelegate {
        private final FileUploadOperation operation;

        public UploadCallback(FileUploadOperation operation) {
            this.operation = operation;
        }

        @Override
        public void run() {
            this.operation.onUploadSocketWrite();
        }
    }
}
