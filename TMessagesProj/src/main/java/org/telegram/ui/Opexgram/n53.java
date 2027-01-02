package org.telegram.ui.Opexgram;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Components.voip.VoIPPiPView;
import org.telegram.ui.Gifts.OnchainOfferSheet;
import org.telegram.ui.Gifts.OnchainSellPriceSheet;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.StatisticActivity;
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
                OnchainOfferSheet.opex_lambda$new$2(view);
                break;
            case 3:
                OnchainSellPriceSheet.opex_lambda$new$1(view);
                break;
            case 4:
                PhotoViewer.getInstance().zoomOut();
                break;
            case 5:
                openUrl(view, "https://play.google.com/store/apps/details?id=org.telegram.messenger");
                break;
            case 6:
                PremiumPreviewFragment.r(view);
                break;
            case 7:
                openUrl(view, "https://fragment.com");
                break;
            case 8:
                ProfileWalletCardDialog.opex_lambda$new$5(view);
                break;
            case 9:
                StarGiftPreviewSheet.n0(view);
                break;
            case 10:
                StarGiftPreviewSheet.opex_lambda$new$1(view);
                break;
            case 11:
                StarGiftPreviewSheet.opex_lambda$new$2(view);
                break;
            case 12:
                StarGiftPreviewSheet.opex_lambda$new$3(view);
                break;
            case 13:
                StarGiftPreviewSheet.opex_lambda$new$4(view);
                break;
            case 14:
                StarGiftPreviewSheet.opex_lambda$new$5(view);
                break;
            case 15:
                StarGiftSheet.ResaleBuyTransferAlert.a(view);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StatisticActivity.q(view);
                break;
            case 17:
                CheckBoxCell checkBox = (CheckBoxCell) view;
                checkBox.setChecked(!checkBox.isChecked(), true);
                break;
            default:
                VoIPPiPView.opex_lambda$new$1(view);
                break;
        }
    }

    private static void openUrl(View view, String url) {
        try {
            view.getContext().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException e) {
            FileLog.e(e);
        }
    }
}
