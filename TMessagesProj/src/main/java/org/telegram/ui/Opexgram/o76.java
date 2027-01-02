package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.collection.LongSparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.WindowVisibilityManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Business.TimezoneSelector;
import org.telegram.ui.Cells.ThemesHorizontalListCell;
import org.telegram.ui.Components.FilterGLThread;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.SlideChooseView;
import org.telegram.ui.Components.TranslateAlert3;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.VideoEditTextureView;
import org.telegram.ui.Components.VideoPlayerCaptions;
import org.telegram.ui.Components.VideoSeekPreviewImage;
import org.telegram.ui.Components.WebPlayerView;
import org.telegram.ui.Components.spoilers.SpoilerEffect;
import org.telegram.ui.Components.spoilers.SpoilersClickDetector;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesListPlaceProvider;
import org.telegram.ui.Stories.StoryCaptionView;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.Stories.recorder.StoryCaptions;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.TooManyCommunitiesActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.ViewPagerActivity;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.WidgetConformanceActivity;
import org.telegram.ui.bots.SuggestedAffiliateProgramsFragment;
import org.telegram.utils.proxy.WebProxyTransport;
import org.telegram.utils.twidget.WidgetConformanceRunner;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;

public final /* synthetic */ class o76 implements StoryViewer.HolderClip, cx6, SpoilersClickDetector.OnSpoilerClickedListener, b54, m01, Utilities.Callback5, Vector.TLDeserializer, SiblingRecyclerPagerLayout.Pages, RecyclerListView.OnItemLongClickListener, ActionBarPopupWindow.onSizeChangedListener, LanguageDetector.StringCallback, SlideChooseView.Callback, xb6, ic5, SearchAdapterHelper.SearchAdapterHelperDelegate, FilterGLThread.FilterGLThreadVideoDelegate, StoryCaptions.Position, ImageReceiver.ImageReceiverDelegate, NativeLifecycleLock.NativeDisposer, OnCompleteListener, AlertDialog.OnButtonClickListener, WebPlayerView.CallJavaResultInterface, b57, WidgetConformanceRunner.Progress, WindowVisibilityManager.OnVisibilityChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(WebView webView, j47 j47Var, Uri uri, boolean z, fo2 fo2Var) {
        WebProxyTransport.a((WebProxyTransport) this.b, webView, j47Var, uri, z, fo2Var);
    }

    public final void accept(Object obj) {
        ((pj2) this.b).c((p61) obj);
    }

    public final Object b() {
        ni5 ni5Var = (ni5) ((bp0) this.b).i;
        SQLiteDatabase a = ni5Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + ni5Var.b.f()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    public final void c(String str) {
        ((WidgetConformanceActivity) this.b).opex_lambda$start$3(str);
    }

    @Override
    public final void onLine(String line) {
        c(line);
    }

    @Override
    public final void jsCallFinished(String value) {
        WebPlayerView.b((WebPlayerView) this.b, value);
    }

    @Override
    public final void onVisibilityChanged(boolean isVisible) {
        WindowVisibilityManager.a((WeakReference<Window>) this.b, isVisible);
    }

    public final boolean canApplySearchResults(int i) {
        return true;
    }

    @Override // org.telegram.ui.Stories.StoryViewer.HolderClip
    public final void clip(Canvas canvas, RectF rectF, float f, boolean z) {
        StoriesListPlaceProvider.b((Path) this.b, canvas, rectF, f, z);
    }

    public final void d(long j, sr4 sr4Var) {
        ey7.b(j, sr4Var, ((zm5) this.b).c);
    }

    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        if (this.a == 6) {
            return TLRPC.TL_stickerSet.a((TLRPC.TL_stickerSet) this.b, inputSerializedData, i, z);
        }
        return TLRPC.TL_stickerSet_layer143.b((TLRPC.TL_stickerSet_layer143) this.b, inputSerializedData, i, z);
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        VideoSeekPreviewImage.i((VideoSeekPreviewImage) this.b, imageReceiver, z, z2, z3);
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        VideoTrack.h((VideoTrack) this.b, j);
    }

    @Override // org.telegram.ui.Stories.recorder.StoryCaptions.Position
    public final long get() {
        return ((VideoPlayerCaptions.Host) this.b).getVideoPosition();
    }

    @Override
    public final LongSparseArray<TLGen_GroupCallParticipant> getExcludeCallParticipants() {
        return null;
    }

    @Override
    public final LongSparseArray<TLGen_User> getExcludeUsers() {
        return null;
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 opex_lambda$open$1;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                opex_lambda$open$1 = ((StoryViewer) obj).opex_lambda$open$1(view, l77Var);
                return opex_lambda$open$1;
            default:
                return ((ViewPagerActivity) obj).onApplyWindowInsets(view, l77Var);
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        ((WalletKeysBackupFragment) this.b).opex_lambda$onClick$15(alertDialog, i);
    }

    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                rm7.b((Intent) obj);
                break;
            default:
                ((a87) obj).b.trySetResult((Object) null);
                break;
        }
    }

    public final void onDataSetChanged(int i) {
        UsersSelectActivity.GroupCreateAdapter.b((UsersSelectActivity.GroupCreateAdapter) this.b, i);
    }

    public final boolean onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                return ThemesHorizontalListCell.i0((ThemesHorizontalListCell) obj, view, i);
            default:
                return TooManyCommunitiesActivity.i((TooManyCommunitiesActivity) obj, view, i);
        }
    }

    public final void onOptionSelected(int i) {
        UniversalAdapter.d((UItem) this.b, i);
    }

    public final void onSetHashtags(ArrayList arrayList, HashMap hashMap) {
    }

    @Override // org.telegram.ui.Components.FilterGLThread.FilterGLThreadVideoDelegate
    public final void onVideoSurfaceCreated(SurfaceTexture surfaceTexture) {
        VideoEditTextureView.b((VideoEditTextureView) this.b, surfaceTexture);
    }

    public final void onSizeChanged() {
        TodoItemMenu.q((TodoItemMenu) this.b);
    }

    @Override // org.telegram.ui.Components.spoilers.SpoilersClickDetector.OnSpoilerClickedListener
    public final void onSpoilerClicked(SpoilerEffect spoilerEffect, float f, float f2) {
        StoryCaptionView.StoryCaptionTextView.TextState.a((StoryCaptionView.StoryCaptionTextView.TextState) this.b, spoilerEffect, f, f2);
    }

    public final void onTouchEnd() {
    }

    public final RecyclerView recyclerView(View view) {
        return ((StarsIntroActivity.StarsTransactionsLayout) this.b).getPageListView(view);
    }

    public final /* synthetic */ void resetToStart(RecyclerView recyclerView) {
        rq5.e(recyclerView);
    }

    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.a;
        Object obj6 = this.b;
        switch (b) {
            case 5:
                ((SuggestedAffiliateProgramsFragment) obj6).onItemClick((UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
            default:
                TimezoneSelector.f((TimezoneSelector) obj6, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
        }
    }

    public final float scrollOffset(RecyclerView recyclerView) {
        return SiblingRecyclerPagerLayout.getStartOffset(recyclerView);
    }

    public final void run(String str) {
        TranslateAlert3.A0((TranslateAlert3) this.b, str);
    }
}
