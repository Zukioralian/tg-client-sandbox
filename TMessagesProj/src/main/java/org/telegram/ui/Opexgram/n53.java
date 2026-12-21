package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.Premium.PremiumNotAvailableBottomSheet;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.Components.voip.VoIPPiPView;
import org.telegram.ui.Gifts.OnchainOfferSheet;
import org.telegram.ui.Gifts.OnchainSellPriceSheet;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Wallet.ProfileWalletCardDialog;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class n53 implements View.OnClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ n53(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                MainTabsActivity.i(view);
                break;
            case 1:
                MediaController mediaController = MediaController.getInstance();
                if (!mediaController.isMessagePaused()) {
                    mediaController.pauseMessage(mediaController.getPlayingMessageObject());
                    break;
                } else {
                    mediaController.playMessage(mediaController.getPlayingMessageObject());
                    break;
                }
            case 2:
                OnchainOfferSheet.lambda$new$2(view);
                break;
            case 3:
                OnchainSellPriceSheet.lambda$new$1(view);
                break;
            case 4:
                PaintView.g0(view);
                break;
            case 5:
                PremiumNotAvailableBottomSheet.k0(view);
                break;
            case 6:
                PremiumPreviewFragment.r(view);
                break;
            case 7:
                ProfileActivity.E(view);
                break;
            case 8:
                ProfileWalletCardDialog.lambda$new$5(view);
                break;
            case 9:
                StarGiftPreviewSheet.lambda$new$0(view);
                break;
            case 10:
                StarGiftPreviewSheet.lambda$new$1(view);
                break;
            case 11:
                StarGiftPreviewSheet.lambda$new$2(view);
                break;
            case 12:
                StarGiftPreviewSheet.lambda$new$3(view);
                break;
            case 13:
                StarGiftPreviewSheet.lambda$new$4(view);
                break;
            case 14:
                StarGiftPreviewSheet.lambda$new$5(view);
                break;
            case 15:
                StarGiftSheet.ResaleBuyTransferAlert.lambda$onUpdateCurrency$3(view);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StatisticActivity.q(view);
                break;
            case 17:
                VoIPHelper.q(view);
                break;
            default:
                VoIPPiPView.lambda$new$1(view);
                break;
        }
    }
}
