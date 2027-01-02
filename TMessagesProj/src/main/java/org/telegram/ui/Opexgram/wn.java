package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Cells.ShareDialogCell;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.FloatingDebug.FloatingDebugView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.RightSlidingDialogContainer;
import org.telegram.ui.Stories.StoryCaptionView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Wallet.TransactionCell;
import org.telegram.ui.Wallet.WalletSendEnterAmount;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

public final /* synthetic */ class wn implements hm1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onAnimationUpdate(im1 im1Var, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((AudioPlayerAlert) obj).opex_lambda$new$0(im1Var, f, f2);
                break;
            case 1:
                ((Bulletin) obj).opex_lambda$show$0(im1Var, f, f2);
                break;
            case 2:
                ChatAttachAlertGramLayout.v((ChatAttachAlertGramLayout) obj, im1Var, f, f2);
                break;
            case 3:
                ((FloatingDebugView) obj).opex_lambda$showFab$9(im1Var, f, f2);
                break;
            case 4:
                ((tz1) obj).a(f);
                break;
            case 5:
                wz1 wz1Var = (wz1) obj;
                wz1Var.z = Utilities.clamp(f, 1.0f, 0.0f);
                wz1Var.a();
                wz1Var.c.requestLayout();
                mn1 mn1Var = wz1Var.o;
                if (mn1Var != null) {
                    mn1Var.run();
                    break;
                }
                break;
            case 6:
                ((LPhotoPaintView) obj).opex_lambda$showTypefaceMenu$29(im1Var, f, f2);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                LoginActivity.w((LoginActivity) obj, im1Var, f, f2);
                break;
            case 8:
                qn3 qn3Var = (qn3) obj;
                qn3Var.n = f;
                qn3Var.k();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((PaintView) obj).opex_lambda$showTypefaceMenu$38(im1Var, f, f2);
                break;
            case 10:
                ((MotionBackgroundDrawable) obj).updateAnimation();
                break;
            case 11:
                PhotoViewer.CaptionScrollView.k((PhotoViewer.CaptionScrollView) obj, im1Var, f, f2);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                RightSlidingDialogContainer.b((RightSlidingDialogContainer) obj, im1Var, f, f2);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ShareDialogCell.b((ShareDialogCell) obj, im1Var, f, f2);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                StoryCaptionView.j((StoryCaptionView) obj, im1Var, f, f2);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                TransactionCell.d((TransactionCell) obj, im1Var, f, f2);
                break;
            case 16:
                WalletSendEnterAmount.w((WalletSendEnterAmount) obj, im1Var, f, f2);
                break;
            default:
                WalletSendEnterAmount.AmountInputView.d((WalletSendEnterAmount.AmountInputView) obj, im1Var, f, f2);
                break;
        }
    }
}
