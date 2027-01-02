package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.BusinessLinksEmptyView;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.AvatarConstructorFragment;
import org.telegram.ui.Components.BlockingUpdateView;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.ChannelMembershipMenu;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Gifts.AcquiredGiftsSheet;
import org.telegram.ui.IArticleViewer;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.bots.AffiliateProgramFragment;
import org.telegram.ui.bots.BotDownloads;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.web.AddressBarList;

public final /* synthetic */ class a0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((AIEditorAlert) obj2).opex_lambda$new$13((Theme.ResourcesProvider) obj, view);
                break;
            case 1:
                ((AIEditorAlert.CreateAiStyleAlert) obj2).opex_lambda$new$8((Theme.ResourcesProvider) obj, view);
                break;
            case 2:
                ((Utilities.Callback) obj2).run((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                AcquiredGiftsSheet.m0((AcquiredGiftsSheet) obj2, (TL_stars.TL_StarGiftAuctionAcquiredGift) obj, view);
                break;
            case 4:
                ActionBarMenuItem.d((ActionBarMenuItem) obj2, (ActionBarMenuItem.SearchFilterView) obj, view);
                break;
            case 5:
                ActionBarMenuItem.Item.b((ActionBarMenuItem.Item) obj2, (ActionBarMenuItem) obj, view);
                break;
            case 6:
                AddressBarList.i((AddressBarList) obj2, (Runnable) obj, view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AffiliateProgramFragment.C((AffiliateProgramFragment) obj2, (Context) obj, view);
                break;
            case 8:
                AlertsCreator.opex_lambda$createBirthdayPickerDialog$155((BottomSheet.Builder) obj2, (Utilities.Callback) obj, view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                AlertsCreator.opex_lambda$createScheduleDatePickerDialog$124((ActionBarMenuItem) obj2, (AlertsCreator.ScheduleDatePickerColors) obj, view);
                break;
            case 10:
                AlertsCreator.opex_lambda$createClearOrDeleteDialogAlertImpl$73((boolean[]) obj2, (b9) obj, view);
                break;
            case 11:
                AlertsCreator.opex_lambda$createSingleChoiceDialog$217((AlertDialog.Builder) obj2, (DialogInterface.OnClickListener) obj, view);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                AlertsCreator.opex_lambda$showDisableSharingInfo$266((boolean[]) obj2, (Runnable) obj, view);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ArticleViewer.y((ArticleViewer) obj2, (Activity) obj, view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ArticleViewer.BlockChannelCell.a((ArticleViewer.BlockChannelCell) obj2, (IArticleViewer) obj, view);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((AudioPlayerAlert) obj2).opex_lambda$new$3((float[]) obj, view);
                break;
            case 16:
                ((AudioPlayerAlert) obj2).opex_lambda$showMenuOptions$41((ItemOptions) obj, view);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((AvatarConstructorFragment) obj2).opex_lambda$showColorPicker$6((boolean[]) obj, view);
                break;
            case 18:
                ((BlockingUpdateView) obj2).opex_lambda$new$1((Context) obj, view);
                break;
            case 19:
                BotStarsActivity.y((BotStarsActivity) obj2, (Context) obj, view);
                break;
            case 20:
                BotWebViewSheet.a((BotWebViewSheet) obj2, (BotDownloads.FileDownload) obj, view);
                break;
            case 21:
                BusinessLinksEmptyView.a((TL_account.TL_businessChatLink) obj2, (BaseFragment) obj, view);
                break;
            case 22:
                ((CaptionPhotoViewer) obj2).opex_lambda$new$4((FrameLayout) obj, view);
                break;
            case 23:
                ChannelAffiliateProgramsFragment.C((BottomSheet) obj2, (TL_payments.connectedBotStarRef) obj, view);
                break;
            case 24:
                ((ChannelMembershipMenu) obj2).opex_lambda$add$0((Runnable) obj, view);
                break;
            case 25:
                ChannelMonetizationLayout.K((ChannelMonetizationLayout) obj2, (BaseFragment) obj, view);
                break;
            case 26:
                ChannelMonetizationLayout.b0((Context) obj2, (TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj, view);
                break;
            case 27:
                ChatActivity.u((ChatActivity) obj2, (String) obj, view);
                break;
            case 28:
                ChatActivity.b9((ChatActivity) obj2, (ItemOptions) obj, view);
                break;
            default:
                ChatActivity.E8((CheckBoxCell) obj2, (AtomicBoolean) obj, view);
                break;
        }
    }
}
