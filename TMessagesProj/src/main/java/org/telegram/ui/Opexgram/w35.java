package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.ActionBar.SimpleActionBarDoneButton;
import org.telegram.ui.Adapters.StickersSearchAdapter;
import org.telegram.ui.Cells.SharedPhotoVideoCell;
import org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorHeaderCell;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.SearchField;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.SearchViewPager;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.Components.StickerEmptyView;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SearchAdsInfoBottomSheet;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.SellGiftEnterPriceSheet;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StealthModeAlert;
import org.telegram.ui.Wallet.ProfileWalletCardDialog;
import org.telegram.ui.iv.RichDetailsCell;
import org.telegram.ui.iv.RichMapCell;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class w35 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ProfileWalletCardDialog) obj).opex_lambda$new$0(view);
                break;
            case 1:
                ProxyListActivity.TextDetailProxyCell.b((ProxyListActivity.TextDetailProxyCell) obj, view);
                break;
            case 2:
                i75 i75Var = (i75) obj;
                if (i75Var.l0(false)) {
                    i75Var.y0(new g75(i75Var, (byte) 5));
                    break;
                }
                break;
            case 3:
                ((ResaleGiftsFragment.Filter) obj).performClick();
                break;
            case 4:
                ((RichDetailsCell) obj).opex_lambda$new$0(view);
                break;
            case 5:
                ((RichMapCell) obj).opex_lambda$new$0(view);
                break;
            case 6:
                SaveToGallerySettingsActivity.h((SaveToGallerySettingsActivity) obj, view);
                break;
            case 7:
                ScrimOptions.e((ScrimOptions) obj, view);
                break;
            case 8:
                SearchAdsInfoBottomSheet.l0((SearchAdsInfoBottomSheet) obj, view);
                break;
            case 9:
                SearchField.a((SearchField) obj, view);
                break;
            case 10:
                SearchTagsList.n((SearchTagsList) obj, view);
                break;
            case 11:
                SearchViewPager.q((SearchViewPager) obj, view);
                break;
            case 12:
                SecretMediaViewer.c((SecretMediaViewer) obj, view);
                break;
            case 13:
                SelectChatUserSheet.v0((SelectChatUserSheet) obj, view);
                break;
            case 14:
                SelectorHeaderCell.a((SelectorHeaderCell) obj, view);
                break;
            case 15:
                ((SellGiftEnterPriceSheet) obj).opex_lambda$new$1(view);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((SendGiftSheet) obj).opex_lambda$new$0(view);
                break;
            case 17:
                ShareTopView.Layout.a((ShareTopView.Layout) obj, view);
                break;
            case 18:
                SharedPhotoVideoCell.b((SharedPhotoVideoCell) obj, view);
                break;
            case 19:
                SimpleActionBarDoneButton.a((SimpleActionBarDoneButton) obj, view);
                break;
            case 20:
                ((StarGiftPreviewSheet) obj).opex_lambda$new$6(view);
                break;
            case 21:
                ((j06) obj).run();
                break;
            case 22:
                ((j06) obj).run();
                break;
            case 23:
                StarGiftSheet.ResaleBuyTransferAlert.d((StarGiftSheet.ResaleBuyTransferAlert) obj, view);
                break;
            case 24:
                ((h36) obj).run();
                break;
            case 25:
                StarsIntroActivity.StarsNeededSheet.HeaderView.a((StarsIntroActivity.StarsNeededSheet.HeaderView) obj, view);
                break;
            case 26:
                Runnable runnable = ((d56) obj).h;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 27:
                StealthModeAlert.o0((StealthModeAlert) obj, view);
                break;
            case 28:
                StickerEmptyView.c((StickerEmptyView) obj, view);
                break;
            default:
                StickersSearchAdapter.a((StickersSearchAdapter) obj, view);
                break;
        }
    }
}
