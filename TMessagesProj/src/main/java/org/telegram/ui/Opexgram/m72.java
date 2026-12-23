package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.Business.GreetMessagesActivity;
import org.telegram.ui.Components.GroupCallPip;
import org.telegram.ui.Components.HashtagsSearchAdapter;
import org.telegram.ui.Components.ImportingAlert;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.conference.GroupCallActivityButtonsLayout;
import org.telegram.ui.Components.conference.message.GroupCallMessageCell;
import org.telegram.ui.Components.glass.GlassTabView;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.Components.voip.GroupCallRenderersContainer;
import org.telegram.ui.Components.voip.LiveCaptionsView;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupCreateFinalActivity;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.NavBottomSheet;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

public final /* synthetic */ class m72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((GiftSheet.CardBackground) obj).invalidate();
                break;
            case 1:
                ((GiftSheet.RibbonDrawable) obj).invalidateSelf();
                break;
            case 2:
                ((GlassTabView) obj).opexReleasePress();
                break;
            case 3:
                ((a82) obj).k();
                break;
            case 4:
                ((GramWallet.SecretPhrase) obj).close();
                break;
            case 5:
                ((NavBottomSheet) obj).dismiss();
                break;
            case 6:
                ((GreetMessagesActivity) obj).opexRecipientsChanged();
                break;
            case 7:
                ((GroupCallActivity.CallEncryptionCellDrawable) obj).opexInvalidate();
                break;
            case 8:
                ((GroupCallActivityButtonsLayout) obj).invalidate();
                break;
            case 9:
                ((GroupCallMessageCell) obj).opexMessageStateUpdated();
                break;
            case 10:
                ((GroupCallMiniTextureView) obj).requestLayout();
                break;
            case 11:
                ((GroupCallPip) obj).opexUpdateAvatars();
                break;
            case 12:
                ((GroupCallRenderersContainer) obj).opexUpdateVisibleParticipant();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((GroupCreateFinalActivity) obj).opexRemoveAvatar();
                break;
            case 14:
                ((HashtagsSearchAdapter) obj).opexScrollToTop();
                break;
            case 15:
                ((zd7) obj).t();
                break;
            case 16:
                ((HttpGetFileTask) obj).opexReportCompleteProgress();
                break;
            case 17:
                ((ImageReceiver) obj).invalidate();
                break;
            case 18:
                ((ImportingAlert) obj).opexFinishAnimation();
                break;
            case 19:
                ((IntroActivity) obj).opexUpdateThemeTextures();
                break;
            case 20:
                ((IntroActivity.EGLThread) obj).opexFinishShutdown();
                break;
            case 21:
                ((VideoFrame.Buffer) obj).release();
                break;
            case 22:
                ((PhotoView) obj).onSwitchSegmentedAnimationStarted(true);
                break;
            case 23:
                try {
                    ((Runnable) obj).run();
                } catch (Exception e) {
                    org.telegram.messenger.FileLog.e(e);
                }
                break;
            case 24:
                ((LiveCaptionsView) obj).opexCleanup();
                break;
            case 25:
                ((SurfaceTexture) obj).release();
                break;
            case 26:
                ((LoginActivity.LoginActivityNewPasswordView) obj).opexFocusNewPassword();
                break;
            case 27:
                ((LoginActivity.LoginActivityPasswordView) obj).opexFocusPassword();
                break;
            case 28:
                ((RLottieImageView) obj).playAnimation();
                break;
            default:
                ((m43) obj).h();
                break;
        }
    }
}
