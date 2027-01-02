package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.DialogsChannelsAdapter;
import org.telegram.ui.Components.Paint.Views.EntityView;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.poll.attached.PollAttachedMediaLink;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.NewsAds;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.PeerColorActivity;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.PremiumFeatureCell;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.Wallet.GramWalletTonConnect;

/* loaded from: classes3.dex */
public final /* synthetic */ class ij implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ij(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ArticleViewer.opex_lambda$setParentActivity$37((gj) obj4, (fj) obj3, (Boolean) obj, (Boolean) obj2);
                break;
            case 1:
                ((BoostViaGiftsBottomSheet) obj4).opex_lambda$new$12((TL_stars.TL_starsGiveawayOption) obj3, (Boolean) obj, (String) obj2);
                break;
            case 2:
                ((Utilities.Callback3) obj4).run((Boolean) obj, (ix) obj2, (jx) obj3);
                break;
            case 3:
                ((ChatActionCell) obj4).opex_lambda$didPressCustomBotButton$11((BaseFragment) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                ((ChatActivity) obj4).opex_lambda$processSelectedOption$369((MessageObject) obj3, (Long) obj, (Runnable) obj2);
                break;
            case 5:
                ((ChatActivity) obj4).opex_lambda$requestLinkPreview$168((Utilities.Callback2) obj3, (TL_account.webPagePreview) obj, (TLRPC.TL_error) obj2);
                break;
            case 6:
                ((ChatActivityEnterView) obj4).opex_lambda$aiAlwaysIntercept$77((String) obj3, (CharSequence) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                ((ChatAttachAlert) obj4).opex_lambda$new$32((ActionBarMenuSubItem) obj3, (Long) obj, (Runnable) obj2);
                break;
            case 8:
                ((ChatAttachAlertPollLayout) obj4).opex_lambda$setAttachedMedia$28((PollAttachedMediaLink) obj3, (TLRPC.WebPage) obj, (TLObject) obj2);
                break;
            case 9:
                ((ChatThemeController) obj4).opex_lambda$requestNextChatThemes$17((ResultCallback) obj3, (TL_account.ChatThemes) obj, (TLRPC.TL_error) obj2);
                break;
            case 10:
                ((DialogsBotsAdapter) obj4).opex_lambda$searchMessages$6((TLRPC.TL_contacts_search) obj3, (TLRPC.TL_contacts_found) obj, (TLRPC.TL_error) obj2);
                break;
            case 11:
                ((DialogsChannelsAdapter) obj4).opex_lambda$searchMessages$3((TLRPC.TL_contacts_search) obj3, (TLRPC.TL_contacts_found) obj, (TLRPC.TL_error) obj2);
                break;
            case 12:
                ((GiftAuctionController) obj4).opex_lambda$requestGiftAuctionInternal$4((Utilities.Callback2) obj3, (TL_payments.TL_StarGiftAuctionState) obj, (TLRPC.TL_error) obj2);
                break;
            case 13:
                GramEarningsWithdraw.opex_lambda$showAvailable$0((ButtonWithCounterView) obj4, (BaseFragment) obj3, (TLRPC.TL_starsRevenueStatus) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                GramWalletTonConnect.opex_lambda$showConnectSheet$76((TL_wallet.inputTonConnectOauthSession[]) obj4, (jb2) obj3, (TL_wallet.inputTonConnectOauthSession) obj, (String) obj2);
                break;
            case 15:
                ((GroupCallActivity) obj4).opex_lambda$new$23((ChatObject.Call) obj3, (Boolean) obj, (HashSet) obj2);
                break;
            case 16:
                ((LinkManager) obj4).opex_lambda$handleOAuth$18((TLRPC.TL_messages_requestUrlAuth) obj3, (TLRPC.UrlAuthResult) obj, (TLRPC.TL_error) obj2);
                break;
            case 17:
                ((LiveCommentsView) obj4).opex_lambda$pollStars$10((TL_phone.getGroupCallStars) obj3, (TL_phone.groupCallStars) obj, (TLRPC.TL_error) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) obj4).opex_lambda$fetchJoinedCommunities$265((Utilities.Callback) obj3, (TLRPC.messages_Chats) obj, (TLRPC.TL_error) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                throw new UnsupportedOperationException();
            case 20:
                OAuthSheet.opex_lambda$handle$7((boolean[]) obj4, (BottomSheet) obj3, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 21:
                ((PaintView) obj4).opex_lambda$showMenuForEntity$50((EntityView) obj3, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                break;
            case 22:
                PasskeysController.opex_lambda$create$4((AlertDialog) obj4, (Utilities.Callback2) obj3, (TL_account.Passkey) obj, (TLRPC.TL_error) obj2);
                break;
            case 23:
                PeerColorActivity.opex_lambda$buy$7((Browser.Progress) obj4, (Utilities.Callback) obj3, (Boolean) obj, (String) obj2);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((PollItemMenu) obj4).opex_lambda$prepareBlur$14((View) obj3, (Bitmap) obj, (Bitmap) obj2);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((PremiumPreviewFragment) obj4).opex_lambda$createView$4((PremiumFeatureCell) obj3, (Long) obj, (Integer) obj2);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((ProfileGiftsContainer.UnpinSheet) obj4).opex_lambda$new$0((StarsController.GiftsList) obj3, (ArrayList) obj, (UniversalAdapter) obj2);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((ScrimOptions) obj4).opex_lambda$prepareBlur$6((View) obj3, (Bitmap) obj, (Bitmap) obj2);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StarGiftSheet.opex_lambda$openWalletTransferAlert$179((dl5) obj4, (Utilities.Callback) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
            default:
                StarGiftSheet.opex_lambda$openMoveToMyGiftsAlert$181((TextView) obj4, (long[]) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
        }
    }
}
