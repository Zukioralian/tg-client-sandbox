package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.LinkActionView;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.Components.PhotoEditorSeekBar;
import org.telegram.ui.Components.PhotoFilterView;
import org.telegram.ui.Components.PillBulletinLayout;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SeekBar;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.poll.PollAddOptionFieldLayout;
import org.telegram.ui.Components.quickforward.BlurVisibilityDrawable;
import org.telegram.ui.Components.quickforward.QuickShareSelectorDrawable;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.ProfileWalletCardDialog;
import org.telegram.ui.iv.RichDetailsCell;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichInlineButtonEditor;
import org.telegram.ui.iv.RichQuoteAuthorCell;
import org.telegram.ui.iv.RichTableCell;
import org.telegram.ui.iv.RichTableCellGrid;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class gs4 implements AlertDialog.OnButtonClickListener, GenericProvider, Utilities.Callback5, NativeLifecycleLock.NativePointerCallable, LinkActionView.Delegate, PhotoEditorSeekBar.PhotoEditorSeekBarDelegate, OnSuccessListener, BlurVisibilityDrawable.DrawRunnable, gt1, ActionBarPopupWindow.onSizeChangedListener, uy4, b54, LanguageDetector.ExceptionCallback, OnCompleteListener, RecyclerListView.OnItemLongClickListener, EditTextCaption.EditTextCaptionDelegate, SeekBar.SeekBarDelegate, RichTableCellGrid.CellSelectionProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs4(vf1 vf1Var, cb5 cb5Var) {
        this.a = (byte) 22;
        this.b = vf1Var;
    }

    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    public final void draw(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PillBulletinLayout.g((PillBulletinLayout) obj, canvas, i);
                break;
            default:
                QuickShareSelectorDrawable.b((QuickShareSelectorDrawable) obj, canvas, i);
                break;
        }
    }

    public final void editLink() {
    }

    public final int get() {
        return ((ActionBarPopupWindow.ActionBarPopupWindowLayout) this.b).getSurfaceColor();
    }

    public final boolean isSeekBarDragAllowed() {
        return true;
    }

    @Override
    @SuppressWarnings("unchecked")
    public final boolean isSelected(org.telegram.tgnet.tl.TL_iv.pageTableCell cell) {
        return ((java.util.Set<org.telegram.tgnet.tl.TL_iv.pageTableCell>) this.b).contains(cell);
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 onApplyWindowInsets;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                onApplyWindowInsets = ((PremiumPreviewFragment) obj).onApplyWindowInsets(view, l77Var);
                return onApplyWindowInsets;
            default:
                return ProfileWalletCardDialog.b((ProfileWalletCardDialog) obj, view, l77Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((PasscodeActivity) obj).lambda$createView$2(alertDialog, i);
                break;
            case 9:
                ((PollCreateActivity) obj).lambda$checkDiscard$2(alertDialog, i);
                break;
            case 12:
                ((PopupNotificationActivity) obj).lambda$onRequestPermissionsResult$0(alertDialog, i);
                break;
            default:
                RichInlineButtonEditor.e((u04) obj, alertDialog, i);
                break;
        }
    }

    public final void onComplete(Task task) {
        PushListenerController.GooglePushListenerServiceProvider.a((PushListenerController.GooglePushListenerServiceProvider) this.b, task);
    }

    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
    }

    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        PollAddOptionFieldLayout.a((PollAddOptionFieldLayout) this.b, i, f, f2, ht1Var);
    }

    public final boolean onItemClick(View view, int i) {
        return ReactedUsersListView.h((ReactedUsersListView) this.b, view, i);
    }

    public final void onProgressChanged(int i, int i2) {
        PhotoFilterView.ToolsAdapter.b((PhotoFilterView.ToolsAdapter) this.b, i, i2);
    }

    public final void onSeekBarContinuousDrag(float f) {
    }

    public final void onSeekBarDrag(float f) {
        RichMessageLayout.RichAudioBlock.c((RichMessageLayout.RichAudioBlock) this.b, f);
    }

    public final void onSeekBarPressed() {
    }

    public final void onSeekBarReleased() {
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow.onSizeChangedListener
    public final void onSizeChanged() {
        ((PollItemMenu) this.b).updateTranslation();
    }

    public final void onSpansChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                RichDetailsCell.b((RichDetailsCell) obj);
                break;
            case 27:
                RichQuoteAuthorCell.b((RichQuoteAuthorCell) obj);
                break;
            default:
                RichTableCell.c((RichTableCell) obj);
                break;
        }
    }

    public final void onSuccess(Object obj) {
        PhotoView.O((PhotoView) this.b, (ha6) obj);
    }

    public final Object provide(Object obj) {
        return PasscodeView.p((sy1) this.b, (MotionBackgroundDrawable) obj);
    }

    public final void removeLink() {
    }

    public final boolean reverseWaveform() {
        return false;
    }

    public final void revokeLink() {
        PermanentLinkBottomSheet.k0((PermanentLinkBottomSheet) this.b);
    }

    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.a;
        Object obj6 = this.b;
        switch (b) {
            case 2:
                ((PasskeysActivity) obj6).onItemClick((UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                PostsSearchContainer.a((PostsSearchContainer) obj6, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
            case 21:
                ((RecyclerListView) obj6).drawBackgroundRect((Canvas) obj, (RectF) obj2, ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                break;
            default:
                RichEditorListView.N1((RichEditorListView[]) obj6, (UItem) obj, (View) obj2, (Integer) obj3, (Float) obj4, (Float) obj5);
                break;
        }
    }

    public final void showUsersForPermanentLink() {
    }

    public /* synthetic */ gs4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(Exception exc) {
        ProfileActivity.lambda$processOnClickOrPress$90((uj) this.b, exc);
    }
}
