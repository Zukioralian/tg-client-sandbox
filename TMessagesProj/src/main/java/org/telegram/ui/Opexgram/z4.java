package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarMenuSlider;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.BusinessIntroActivity;
import org.telegram.ui.Business.ChatAttachAlertQuickRepliesLayout;
import org.telegram.ui.Business.ChatbotsActivity;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.ChannelBoostLayout;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.Components.Premium.boosts.adapters.BoostAdapter;
import org.telegram.ui.Components.poll.sheets.CountrySelectBottomSheet;
import org.telegram.ui.ContactAddActivity;
import org.telegram.ui.Dictation.DictationController;
import org.telegram.ui.EnableTopicsActivity;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.CaptionContainerView;
import org.telegram.ui.Stories.recorder.CollageLayoutView2;
import org.telegram.ui.Stories.recorder.FlashViews;
import org.telegram.ui.VoiceLive.VoiceLiveOverlay;
import org.telegram.ui.bots.BotBiometrySettings;
import org.telegram.ui.community.CommunityCreateActivity;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class z4 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ActionBarMenuSlider) obj2).opex_lambda$new$1((Bitmap) obj);
                break;
            case 1:
                ((AlertDialog) obj2).opex_lambda$prepareBlurSnapshot$9((Bitmap) obj);
                break;
            case 2:
                AlertsCreator.j0((v8) obj2, (Object[]) obj);
                break;
            case 3:
                ((ArticleViewer.Sheet) obj2).opex_lambda$new$0((Integer) obj);
                break;
            case 4:
                BoostAdapter.a((BoostAdapter) obj2, (HashMap) obj);
                break;
            case 5:
                BoostDialogs.y((MessageObject) obj2, (TLRPC.payments_GiveawayInfo) obj);
                break;
            case 6:
                BotBiometrySettings.e((BotBiometrySettings) obj2, (ArrayList) obj);
                break;
            case 7:
                BotPreviewsEditContainer.b((BotPreviewsEditContainer) obj2, (String) obj);
                break;
            case 8:
                BotWebViewContainer.WebViewProxy.a((BotWebViewContainer.WebViewProxy) obj2, (Boolean) obj);
                break;
            case 9:
                ((BusinessIntroActivity) obj2).opex_lambda$createView$1((Integer) obj);
                break;
            case 10:
                ((CaptionContainerView) obj2).updateKeyboard(((Integer) obj).intValue());
                break;
            case 11:
                CaptionPhotoViewer.w((CaptionPhotoViewer) obj2, (CharSequence) obj);
                break;
            case 12:
                ((ChannelBoostLayout) obj2).opex_lambda$loadStatistic$2((TL_stories.TL_premium_boostsStatus) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ChannelMonetizationLayout) obj2).opex_lambda$initLevel$32((TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 14:
                ((VoiceLiveOverlay) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 15:
                ((ChatAttachAlertQuickRepliesLayout) obj2).opex_lambda$new$1((Object[]) obj);
                break;
            case 16:
                ((RichEditorListView.SelectionEdit) obj2).replaceWith((TL_iv.RichMessage) obj);
                break;
            case 17:
                ((ChatThemeController) obj2).opex_lambda$init$0((List) obj);
                break;
            case 18:
                ((ChatbotsActivity) obj2).opex_lambda$setValue$21((TL_account.connectedBots) obj);
                break;
            case 19:
                CollageLayoutView2.a((CollageLayoutView2) obj2, (Float) obj);
                break;
            case 20:
                CommunityCreateActivity.f((CommunityCreateActivity) obj2, (ArrayList) obj);
                break;
            case 21:
                ((ContactAddActivity) obj2).opex_lambda$createView$13((TL_account.TL_birthday) obj);
                break;
            case 22:
                CountrySelectBottomSheet.o0((CountrySelectBottomSheet) obj2, (Pair) obj);
                break;
            case 23:
                ((DialogCell) obj2).opex_lambda$showPremiumBlocked$5((Object[]) obj);
                break;
            case 24:
                ((DialogsAdapter) obj2).onOpenBot((TLRPC.User) obj);
                break;
            case 25:
                ((DialogsBotsAdapter) obj2).openBot((TLRPC.User) obj);
                break;
            case 26:
                ((DialogsSearchAdapter) obj2).openBotApp((TLRPC.User) obj);
                break;
            case 27:
                DictationController.r((DictationController) obj2, (CharSequence) obj);
                break;
            case 28:
                ((EnableTopicsActivity) obj2).onLayoutSelected(((Integer) obj).intValue());
                break;
            default:
                FlashViews.d((FlashViews) obj2, (Runnable) obj);
                break;
        }
    }
}
