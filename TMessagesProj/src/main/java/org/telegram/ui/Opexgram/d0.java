package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.BusinessBotButton;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.Cells.RadioButtonCell;
import org.telegram.ui.Cells.TextDetailCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChooseDownloadQualityLayout;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatActivityEnterTopView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.CreateRtmpStreamBottomSheet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.EditTextEmoji;
import org.telegram.ui.Components.GigagroupConvertAlert;
import org.telegram.ui.Components.MessagePreviewView;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.CaptionStory;
import org.telegram.ui.community.sheet.CommunityAddOptionsSheet;
import org.telegram.utils.proxy.ProxySettings;

public final /* synthetic */ class d0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                AIEditorAlert.AiStyleAlert.p0((AIEditorAlert.AiStyleAlert) obj3, (TL_aicompose.AiComposeTone) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 1:
                AlertsCreator.opex_lambda$showSecretLocationAlert$41((ArrayList) obj3, (Runnable) obj2, (AlertDialog.Builder) obj, view);
                break;
            case 2:
                AlertsCreator.opex_lambda$createSuggestedMessageDatePickerDialog$255((boolean[]) obj3, (AlertsCreator.ScheduleDatePickerDelegate) obj2, (BottomSheet.Builder) obj, view);
                break;
            case 3:
                AlertsCreator.opex_lambda$createAccountSelectDialog$220((AlertDialog[]) obj3, (Runnable) obj2, (AlertsCreator.AccountSelectDelegate) obj, view);
                break;
            case 4:
                AndroidUtilities.c((ProxySettings) obj3, (Activity) obj2, (Runnable) obj, view);
                break;
            case 5:
                ArticleViewer.R((ArticleViewer) obj3, (String) obj2, (ArticleViewer.PageLayout) obj, view);
                break;
            case 6:
                AuctionBidSheet.v0((AuctionBidSheet) obj3, (boolean[]) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AuctionJoinSheet.F0((AuctionJoinSheet) obj3, (boolean[]) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 8:
                AuctionJoinSheet.r0((AuctionJoinSheet) obj3, (Context) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                BusinessBotButton.b((BusinessBotButton) obj3, (ChatActivity) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 10:
                CaptionStory.x((CaptionStory) obj3, (FrameLayout) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 11:
                ChatActivity.x8((ChatActivity) obj3, (TL_keyboard.KeyboardInlineButton) obj2, (MessageObject) obj, view);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChatActivity.m6((ChatActivity) obj3, (View) obj2, (TLRPC.ReactionCount) obj, view);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ChatActivity.f((ReactedUsersListView) obj3, (ActionBarPopupWindow.ActionBarPopupWindowLayout) obj2, (int[]) obj, view);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ChatActivity.P((ChatActivity) obj3, (boolean[]) obj2, (Context) obj, view);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ChatActivity.g7((ChatActivity) obj3, (ChatActivityEnterTopView.EditViewButton) obj2, (boolean[]) obj, view);
                break;
            case 16:
                ((ChatAttachAlert) obj3).opex_lambda$new$24((BaseFragment) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((ChatAttachAlert) obj3).opex_lambda$new$25((MessageObject) obj2, (MessagePreviewView.ToggleButton) obj, view);
                break;
            case 18:
                ChatEditActivity.j0((ChatEditActivity) obj3, (RadioButtonCell[]) obj2, (BottomSheet.Builder) obj, view);
                break;
            case 19:
                ChatbotSheet.v0((ChatbotSheet) obj3, (TL_account.TL_connectedBot) obj2, (Runnable) obj, view);
                break;
            case 20:
                ChooseDownloadQualityLayout.a((ChooseDownloadQualityLayout) obj3, (MessageObject) obj2, (VideoPlayer.Quality) obj, view);
                break;
            case 21:
                CommunityAddOptionsSheet.o0((CommunityAddOptionsSheet) obj3, (Utilities.Callback) obj2, (TLRPC.Chat) obj, view);
                break;
            case 22:
                ContactAddActivity.l((ContactAddActivity) obj3, (Context) obj2, (TLRPC.User) obj, view);
                break;
            case 23:
                ((CreateRtmpStreamBottomSheet) obj3).opex_lambda$new$2((Utilities.Callback) obj2, (ButtonWithCounterView) obj, view);
                break;
            case 24:
                CreateRtmpStreamBottomSheet.TextDetailCellFactory.a((CreateRtmpStreamBottomSheet.TextDetailCellFactory) obj3, (Context) obj2, (TextDetailCell) obj, view);
                break;
            case 25:
                EditTextCaption.t((EditTextCaption) obj3, (EditTextBoldCursor) obj2, (my) obj, view);
                break;
            case 26:
                ((EditTextEmoji) obj3).opex_lambda$new$1((SizeNotifierFrameLayout) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 27:
                GiftOfferSheet.v0((GiftOfferSheet) obj3, (Context) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 28:
                GiftSheet.P0((GiftSheet) obj3, (FrameLayout) obj2, (ResaleGiftsFragment.BalancePill) obj, view);
                break;
            default:
                ((GigagroupConvertAlert) obj3).opex_lambda$new$1((Context) obj2, (BaseFragment) obj, view);
                break;
        }
    }
}
