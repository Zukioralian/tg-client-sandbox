package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.AlertDialogDecor;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.AutoDeleteMessagesActivity;
import org.telegram.ui.Business.BusinessBotButton;
import org.telegram.ui.Business.BusinessLinksActivity;
import org.telegram.ui.Cells.AboutLinkCell;
import org.telegram.ui.Cells.ActiveGiftAuctionsHintCell;
import org.telegram.ui.Cells.ArchivedStickerSetCell;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.Components.AdminLogFilterAlert2;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AvatarConstructorFragment;
import org.telegram.ui.Components.BlockingUpdateView;
import org.telegram.ui.Components.BotProfileWidgetPage;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Gifts.AcquiredGiftsSheet;
import org.telegram.ui.Gifts.AuctionWearingSheet;
import org.telegram.ui.Stories.recorder.CaptionContainerView;
import org.telegram.ui.Stories.recorder.CaptionStory;
import org.telegram.ui.bots.BotKeyboardView;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.web.AddressBarList;

public final /* synthetic */ class q0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((AboutLinkCell) obj).opex_lambda$new$0(view);
                break;
            case 1:
                ((a4) obj).run();
                break;
            case 2:
                AcquiredGiftsSheet.n0((AcquiredGiftsSheet) obj, view);
                break;
            case 3:
                ActionBarMenu.a((ActionBarMenu) obj, view);
                break;
            case 4:
                ActiveGiftAuctionsHintCell.a((ActiveGiftAuctionsHintCell) obj, view);
                break;
            case 5:
                AddressBarList.g((AddressBarList) obj, view);
                break;
            case 6:
                AdminLogFilterAlert2.n0((AdminLogFilterAlert2) obj, view);
                break;
            case 7:
                ((AlertDialogDecor) obj).opex_lambda$show$1(view);
                break;
            case 8:
                AlertsCreator.R3((AtomicBoolean) obj, view);
                break;
            case 9:
                ((ArchivedStickerSetCell) obj).opex_lambda$new$0(view);
                break;
            case 10:
                ((ArticleViewer.PageLayout) obj).opex_lambda$createErrorContainer$5(view);
                break;
            case 11:
                AuctionWearingSheet.u0((AuctionWearingSheet) obj, view);
                break;
            case 12:
                ((AutoDeleteMessagesActivity) obj).opex_lambda$updateItems$2(view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                AvatarConstructorFragment.k((AvatarConstructorFragment) obj, view);
                break;
            case 14:
                BlockingUpdateView.c((BlockingUpdateView) obj, view);
                break;
            case 15:
                BotKeyboardView.a((BotKeyboardView) obj, view);
                break;
            case 16:
                BotProfileWidgetPage.a((BotProfileWidgetPage) obj, view);
                break;
            case 17:
                Bulletin.UndoButton.a((Bulletin.UndoButton) obj, view);
                break;
            case 18:
                ((BusinessBotButton) obj).opex_lambda$new$0(view);
                break;
            case 19:
                BusinessLinksActivity.BusinessLinkView.a((BusinessLinksActivity.BusinessLinkView) obj, view);
                break;
            case 20:
                ((a4) obj).run();
                break;
            case 21:
                CaptionContainerView.a((CaptionContainerView) obj, view);
                break;
            case 22:
                CaptionPhotoViewer.y((CaptionPhotoViewer) obj, view);
                break;
            case 23:
                CaptionStory.u((CaptionStory) obj, view);
                break;
            case 24:
                ChannelAffiliateProgramsFragment.x((l) obj, view);
                break;
            case 25:
                ((ChannelColorActivity) obj).opex_lambda$createView$5(view);
                break;
            case 26:
                ChatActivityEnterView.r0((pj0) obj, view);
                break;
            case 27:
                ChatAttachAlertLocationLayout.w((ChatAttachAlertLocationLayout) obj, view);
                break;
            case 28:
                ChatAttachAlertRichLayout.k((ChatAttachAlertRichLayout) obj, view);
                break;
            default:
                ((yp0) obj).b();
                break;
        }
    }
}
