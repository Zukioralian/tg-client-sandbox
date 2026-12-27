package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.BroadcastNetwork;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;
import org.telegram.messenger.utils.CountdownTimer;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.RightSlidingDialogContainer;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ShareDialogCell;
import org.telegram.ui.Cells.SharedPhotoVideoCell2;
import org.telegram.ui.Charts.BaseChartView;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.Paint.Views.StickerView;
import org.telegram.ui.Components.Premium.boosts.SelectorBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SearchDownloadsContainer;
import org.telegram.ui.Components.SearchViewPager;
import org.telegram.ui.Components.SenderSelectPopup;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.StickersArchiveAlert;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.WallpaperParallaxEffect;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.SpeechSettingsActivity;
import org.telegram.ui.Gifts.GiftMarketMorphMenu;
import org.telegram.ui.RtmpStreamActivity;
import org.telegram.ui.SelectStoriesBottomSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarGiftUniqueActionLayout;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.SelfStoryViewsPage;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesListPlaceProvider;
import org.telegram.ui.TopicsFragment;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

public final /* synthetic */ class qg5 implements BaseFragment.PreviewDelegate, BlurredBackgroundProviderBuilder.ColorProvider, BroadcastNetwork.StreamChannelsListener, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, RecyclerListView.OnItemLongClickListener, DialogsActivity.DialogsActivityDelegate, ic5, RecyclerListView.OnItemClickListenerExtended, StoriesListPlaceProvider.LoadNextInterface, uy4, CheckBoxBase.ProgressDelegate, ImageReceiver.ImageReceiverDelegate, WallpaperParallaxEffect.Callback, Utilities.Callback2Return, GiftMarketMorphMenu.Backdrop, CountdownTimer.Callback, gt1, Utilities.Callback5, BaseChartView.DateSelectionListener, OnSuccessListener, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, String str, Drawable drawable) {
    }

    private final void b(int i, String str, Drawable drawable) {
    }

    private final void c(ImageReceiver imageReceiver) {
    }

    private final void e(ImageReceiver imageReceiver) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    public final boolean canSelectStories() {
        return false;
    }

    public final void d(long j, sr4 sr4Var) {
        ey7.a(j, sr4Var, ((zm5) this.b).c);
    }

    public final boolean didSelectDialogs(DialogsActivity dialogsActivity, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, TopicsFragment topicsFragment) {
        return SearchViewPager.u((SearchViewPager) this.b, dialogsActivity, arrayList, charSequence, z, z2, i, i2, topicsFragment);
    }

    public final boolean didSelectStories(DialogsActivity dialogsActivity) {
        return false;
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                SharedPhotoVideoCell2.c((SharedPhotoVideoCell2) obj, imageReceiver, z, z2, z3);
                break;
            default:
                StickerView.O((StickerView) obj, imageReceiver, z, z2, z3);
                break;
        }
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
        byte b = this.a;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                RtpTransceiver transceiver = (RtpTransceiver) obj;
                transceiver.getSender().dispose();
                transceiver.getReceiver().dispose();
                JniCommon.nativeReleaseRef(j);
                break;
        }
    }

    @Override // org.telegram.ui.Gifts.GiftMarketMorphMenu.Backdrop
    public final void draw(Canvas canvas) {
        ((SpeechSettingsActivity) this.b).lambda$showVariants$8(canvas);
    }

    @Override
    public final void onStreamChannels(ArrayList<TL_phone.TL_groupCallStreamChannel> channels) {
        ((RtmpStreamPlayer) this.b).lambda$new$0(channels);
    }

    @Override
    public final void onDateSelected(long j) {
        StatisticActivity.BaseChartCell.b((StatisticActivity.BaseChartCell) this.b, j);
    }

    public final int get() {
        return SenderSelectPopup.n((SenderSelectPopup) this.b);
    }

    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return RtmpStreamActivity.s((IntSupplier) this.b, resourcesProvider, z);
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void loadNext(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                if (obj != null) {
                    ((SelfStoryViewsPage.ViewsModel) obj).loadNext();
                }
                break;
            default:
                if (z) {
                    ((StoriesController.StoriesList) obj).load(false, 30);
                }
                break;
        }
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        StickersArchiveAlert.a((StickersArchiveAlert) this.b, alertDialog, i);
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        ((StarGiftUniqueActionLayout) this.b).lambda$new$0(i, f, f2, ht1Var);
    }

    public final boolean onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                return SearchDownloadsContainer.d((SearchDownloadsContainer) obj, view, i);
            default:
                return SelectStoriesBottomSheet.o0((SelectStoriesBottomSheet) obj, view, i);
        }
    }

    public final void onOffsetsChanged(int i, int i2, float f) {
        SizeNotifierFrameLayout.b((SizeNotifierFrameLayout) this.b, i, i2, f);
    }

    public final void onSuccess(Object obj) {
        StickerMakerView.g((StickerMakerView) this.b, (List) obj);
    }

    @Override // org.telegram.messenger.utils.CountdownTimer.Callback
    public final void onTimerUpdate(long j) {
        ((StarGiftSheet.StarGiftDrawableIcon) this.b).lambda$setCountdownRemainingTime$0(j);
    }

    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.a;
        Object obj6 = this.b;
        switch (b) {
            case 24:
                ((StarsController) obj6).lambda$loadStarGifts$103((ArrayList) obj, (Integer) obj2, (Long) obj3, (ArrayList) obj4, (ArrayList) obj5);
                break;
            default:
                ((StarsIntroActivity.StarsTransactionsLayout.Page) obj6).onClick((UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
        }
    }

    public final void setProgress(float f) {
        ShareDialogCell.c((ShareDialogCell) this.b, f);
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        SelectorBottomSheet.v0((SelectorBottomSheet) this.b, view, i, f, f2);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    public final Object run(Object obj, Object obj2) {
        return (CharSequence) ((Utilities.CallbackReturn) this.b).run((Integer) obj2);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment.PreviewDelegate
    public final void finishFragment() {
        ((RightSlidingDialogContainer) this.b).finishPreview();
    }
}
