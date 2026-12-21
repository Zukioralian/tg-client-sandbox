package org.telegram.ui.Opexgram;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.CameraScanActivity;
import org.telegram.ui.Cells.ShareDialogCell;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.SenderSelectPopup;
import org.telegram.ui.Components.SenderSelectView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.MainTabsLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletDiamondView;
import org.telegram.ui.Wallet.WalletSendEnterAmount;

public final /* synthetic */ class u40 implements gm1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onAnimationEnd(im1 im1Var, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((Bulletin) obj).lambda$show$1(im1Var, z, f, f2);
                break;
            case 1:
                Bulletin.Layout.SpringTransition.lambda$animateExit$2((Runnable) obj, im1Var, z, f, f2);
                break;
            case 2:
                CameraScanActivity.o((CameraScanActivity) obj, im1Var, z, f, f2);
                break;
            case 3:
                ((ChatAttachAlert) obj).lambda$onCustomOpenAnimation$59(im1Var, z, f, f2);
                break;
            case 4:
                ChatAttachAlertGramLayout.w((ChatAttachAlertGramLayout) obj, im1Var, z, f, f2);
                break;
            case 5:
                tz1 tz1Var = (tz1) obj;
                tz1Var.I = null;
                tz1Var.a(1.0f);
                break;
            case 6:
                wz1 wz1Var = (wz1) obj;
                if (!z) {
                    wz1Var.f();
                    break;
                }
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                MainTabsLayout.f((MainTabsLayout) obj, im1Var, z, f, f2);
                break;
            case 8:
                qn3 qn3Var = (qn3) obj;
                if (!z) {
                    qn3Var.n = qn3Var.b.d;
                    qn3Var.k();
                    break;
                }
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                PhotoViewer.CaptionScrollView.j((PhotoViewer.CaptionScrollView) obj, im1Var, z, f, f2);
                break;
            case 10:
                ((SenderSelectPopup) obj).lambda$startDismissAnimation$9(im1Var, z, f, f2);
                break;
            case 11:
                ((SenderSelectView) obj).lambda$setProgress$3(im1Var, z, f, f2);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((ShareAlert) obj).lambda$collapseTopics$25(im1Var, z, f, f2);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ShareDialogCell.a((ShareDialogCell) obj, im1Var, z, f, f2);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                WalletDiamondView.f((WalletDiamondView) obj, im1Var, z, f, f2);
                break;
            default:
                WalletSendEnterAmount.F((WalletSendEnterAmount) obj, im1Var, z, f, f2);
                break;
        }
    }
}
