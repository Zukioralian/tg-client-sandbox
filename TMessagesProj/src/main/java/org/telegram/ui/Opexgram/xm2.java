package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Cells.PhotoAttachPhotoCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.JoinToSendSettingsView;
import org.telegram.ui.Components.Paint.Views.MaskPaintView;
import org.telegram.ui.Components.Paint.Views.PaintToolsView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.Premium.PremiumButtonView;
import org.telegram.ui.Components.voip.LiveCaptionsDrawable;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PinchToZoomHelper;
import org.telegram.ui.ProfileStoriesCollectionTabs;
import org.telegram.ui.ProxySettingsActivity;
import org.telegram.ui.QrShare.QrScanOverlay;
import org.telegram.ui.QrShare.QrShareActivity;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.PaidReactionButton;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;
import org.telegram.ui.Stories.recorder.PreviewButtons;

public final /* synthetic */ class xm2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ItemOptions.DimView) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                JoinToSendSettingsView.a((JoinToSendSettingsView) obj, valueAnimator);
                break;
            case 2:
                LimitPreviewView.a((LimitPreviewView) obj, valueAnimator);
                break;
            case 3:
                ((LiveCaptionsDrawable) obj).opex_lambda$setOn$0(valueAnimator);
                break;
            case 4:
                LiveCommentsView.LiveCommentView comment = (LiveCommentsView.LiveCommentView) obj;
                float progress = (Float) valueAnimator.getAnimatedValue();
                if (comment.background != null) {
                    comment.background.setAlpha((int) (255 * AndroidUtilities.lerp(comment.backgroundViewAlpha, 1f, progress)));
                    comment.layout.invalidate();
                }
                break;
            case 5:
                LocationActivity.Q((LocationActivity) obj, valueAnimator);
                break;
            case 6:
                ((MaskPaintView) obj).onRenderViewAlphaUpdate(valueAnimator);
                break;
            case 7:
                qn3 qn3Var = (qn3) obj;
                qn3Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn3Var.l = floatValue;
                qn3Var.m = floatValue;
                qn3Var.k();
                break;
            case 8:
                ((MultipleStoriesSelector) obj).opex_lambda$showList$4(valueAnimator);
                break;
            case 9:
                ((if4) obj).b(valueAnimator);
                break;
            case 10:
                sh4 sh4Var = (sh4) obj;
                sh4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = (View) sh4Var.d.get();
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi4Var.c();
                break;
            case 12:
                ((al4) obj).b(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                wj4 wj4Var = (wj4) obj;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (intValue != wj4Var.n) {
                    wj4Var.n = intValue;
                    wj4Var.requestLayout();
                    j53 j53Var = (j53) wj4Var.r;
                    if (j53Var != null) {
                        j53Var.n(intValue);
                        break;
                    }
                }
                break;
            case 14:
                dk4 dk4Var = (dk4) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (dk4Var.n != floatValue2) {
                    dk4Var.n = floatValue2;
                    dk4Var.f();
                    break;
                }
                break;
            case 15:
                gm4 gm4Var = (gm4) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm4Var.n.setProgress(floatValue3, false);
                int round = Math.round((Utilities.clamp01(floatValue3) * gm4Var.w) + 0.0f);
                if (round != gm4Var.x) {
                    gm4Var.x = round;
                    gm4Var.g(round);
                    break;
                }
                break;
            case 16:
                np4 np4Var = (np4) obj;
                np4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) np4Var.a.get();
                if (textView != null) {
                    textView.invalidate();
                    break;
                }
                break;
            case 17:
                PaidReactionButton.PaidReactionButtonEffectsView.c((PaidReactionButton.PaidReactionButtonEffectsView) obj, valueAnimator);
                break;
            case 18:
                PaintToolsView.e((PaintToolsView) obj, valueAnimator);
                break;
            case 19:
                PasscodeActivity.n((PasscodeActivity) obj, valueAnimator);
                break;
            case 20:
                PeerStoriesView.PeerHeaderView.a((PeerStoriesView.PeerHeaderView) obj, valueAnimator);
                break;
            case 21:
                PhotoAttachPhotoCell cell = (PhotoAttachPhotoCell) obj;
                if (cell.getParent() instanceof View) {
                    ((View) cell.getParent()).invalidate();
                }
                break;
            case 22:
                PinchToZoomHelper.a((PinchToZoomHelper) obj, valueAnimator);
                break;
            case 23:
                PremiumButtonView.b((PremiumButtonView) obj, valueAnimator);
                break;
            case 24:
                ((PreviewButtons) obj).opex_lambda$appear$0(valueAnimator);
                break;
            case 25:
                ProfileStoriesCollectionTabs.a((ProfileStoriesCollectionTabs) obj, valueAnimator);
                break;
            case 26:
                ((ProfileStoriesView) obj).opex_lambda$animateBounce$3(valueAnimator);
                break;
            case 27:
                ProxySettingsActivity.e((ProxySettingsActivity) obj, valueAnimator);
                break;
            case 28:
                ((QrScanOverlay) obj).opex_lambda$animate$5(valueAnimator);
                break;
            default:
                ((QrShareActivity) obj).opex_lambda$onCustomTransitionAnimation$9(valueAnimator);
                break;
        }
    }
}
