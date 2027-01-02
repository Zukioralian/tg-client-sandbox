package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.CountdownTimer;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.AvatarPreviewer;
import org.telegram.ui.BasePermissionsActivity;
import org.telegram.ui.Cells.ActiveGiftAuctionsHintCell;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AdminLogFilterAlert2;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AnimatedLinearLayout;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.AttachBotIntroTopView;
import org.telegram.ui.Components.AttachSheetDialog;
import org.telegram.ui.Components.AutoDeletePopupWrapper;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SeekBar;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.bots.AffiliateProgramFragment;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;
import org.telegram.utils.glass.BaseFragmentSimpleGlass;
import org.telegram.utils.glass.GlassEngine;

public final /* synthetic */ class g0 implements AlertDialog.OnButtonClickListener, b54, ActionBarPopupWindow.OnDispatchKeyEventListener, CountdownTimer.Callback, RecyclerListView.OnItemClickListenerExtended, NumberPicker.OnScrollListener, MessagesStorage.BooleanCallback, NumberPicker.OnValueChangeListener, gw2, SeekBar.SeekBarDelegate, ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer.Delegate, ImageReceiver.ImageReceiverDelegate, AlertsCreator.ScheduleDatePickerDelegate, eb6, GlassEngine.GlassInvalidationListener, gt1, LimitPreviewView.DarkGradientProvider, Utilities.Callback2Return, RecyclerListView.OnItemLongClickListener {

    @Override
    public android.graphics.Paint setDarkGradientLocation(float x, float y) {
        throw new AbstractMethodError();
    }
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, String str, Drawable drawable) {
    }

    private final void g(int i, String str, Drawable drawable) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    public final void b(boolean z) {
    }

    public final boolean c() {
        return false;
    }

    public final boolean d(float f) {
        return false;
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        AutoDeletePopupWrapper.onCustomAutoDeleteDate((AutoDeletePopupWrapper.Callback) this.b, z, i, i2);
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((AttachBotIntroTopView) obj).onImageSet(imageReceiver, z, z2, z3);
                break;
            default:
                ((BackupImageView) obj).onImageSet(imageReceiver, z, z2, z3);
                break;
        }
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
        byte b = this.a;
    }

    public final void e() {
    }

    public final void f() {
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final boolean isSeekBarDragAllowed() {
        return true;
    }

    public final void j(kw kwVar, r65 r65Var) throws org.json.JSONException {
        BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) this.b, kwVar, r65Var);
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 applyWindowInsets;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return ((ActionBarLayout) obj).onApplyWindowInsetsCompat(view, l77Var);
            case 16:
                applyWindowInsets = ((AttachSheetDialog) obj).onApplyWindowInsetsCompat(view, l77Var);
                return applyWindowInsets;
            default:
                return ((AvatarPreviewer) obj).onApplyWindowInsetsCompat(view, l77Var);
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((AIEditorAlert.CreateAiStyleAlert) obj).onDeleteToneConfirmed(alertDialog, i);
                break;
            case 5:
                ((AffiliateProgramFragment) obj).onStopProgramConfirmed(alertDialog, i);
                break;
            case 6:
                AffiliateProgramFragment.onProgramUpdateConfirmed((j7) obj, alertDialog, i);
                break;
            case 10:
                ((wb) obj).run();
                break;
            case 11:
                ((l) obj).run();
                break;
            case 23:
                ((BasePermissionsActivity) obj).onOpenPermissionSettings(alertDialog, i);
                break;
            default:
                BoostDialogs.onGiveawayPrizeSelected((TLGen_payments_GiveawayInfo_giveawayInfoResults) obj, alertDialog, i);
                break;
        }
    }

    public final void onDismiss(boolean z) {
        ((ArticleViewer.PageLayout) this.b).onSwipeDismiss(z);
    }

    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        ((ActionBarMenuItem) this.b).onPopupKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        ((Switch) this.b).invalidate();
    }

    public final void onGlassInvalidated(int i) {
        ((BaseFragmentSimpleGlass) this.b).invalidate(i);
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
    public final boolean onItemClick(View view, int i) {
        return ((BotPreviewsEditContainer.BotPreviewsEditLangContainer) this.b).onPreviewItemLongClick(view, i);
    }

    public final void onItemsChanged(kw2 kw2Var) {
        ((AnimatedLinearLayout) this.b).onAnimatedItemsChanged();
    }

    @Override // org.telegram.ui.Components.NumberPicker.OnScrollListener
    public final void onScrollStateChange(NumberPicker numberPicker, int i) {
        AlertsCreator.onBirthdayPickerScroll((t8) this.b, numberPicker, i);
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final void onSeekBarContinuousDrag(float f) {
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final void onSeekBarDrag(float f) {
        ((ArticleViewer.BlockAudioCell) this.b).onAudioSeek(f);
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final void onSeekBarPressed() {
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final void onSeekBarReleased() {
    }

    public final void onTimerUpdate(long j) {
        ((ActiveGiftAuctionsHintCell.CountDown) this.b).updateTimer(j);
    }

    @Override // org.telegram.ui.Components.NumberPicker.OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        AlertsCreator.onAutoDeletePickerValueChanged((AnimatedTextView) this.b, numberPicker, i, i2);
    }

    @Override // org.telegram.ui.Components.SeekBar.SeekBarDelegate
    public final boolean reverseWaveform() {
        return false;
    }

    public final Object run(Object obj, Object obj2) {
        return ((BotPreviewsEditContainer) this.b).onPreviewTabClick((Integer) obj, (Integer) obj2);
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final void onItemClick(View view, int i, float f, float f2) {
        ((AdminLogFilterAlert2) this.b).onFilterItemClick(view, i, f, f2);
    }

    public final void run(boolean z) {
        AlertsCreator.dispatchClearOrDeleteResult((MessagesStorage.BooleanCallback) this.b, z);
    }
}
