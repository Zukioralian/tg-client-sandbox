package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessageSuggestionParams;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.BusinessLinksActivity;
import org.telegram.ui.Business.ChatAttachAlertQuickRepliesLayout;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatBackgroundDrawable;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertAudioLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Views.CaptionsView;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.RevenueSharingAdsInfoBottomSheet;
import org.telegram.ui.Stories.recorder.CaptionsController;
import org.telegram.ui.bots.BotLocation;
import org.telegram.ui.bots.BotShareSheet;
import org.telegram.ui.community.CommunityCreateActivity;
import org.telegram.ui.community.CommunitySheet;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.utils.wallpaper.WallpaperBitmapHolder;

public final /* synthetic */ class k0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((AIEditorAlert.Tabs.Tab) obj3).opex_lambda$set$0((String) obj2, (TLRPC.TL_messages_stickerSet) obj);
                break;
            case 1:
                ArticleViewer.b0((ArticleViewer) obj3, (Activity) obj2, (Integer) obj);
                break;
            case 2:
                ArticleViewer.L((ArticleViewer.PageLayout) obj3, (Activity) obj2, (String) obj);
                break;
            case 3:
                BotLocation.c((BotLocation) obj3, (Utilities.Callback2) obj2, (int[]) obj);
                break;
            case 4:
                BotLocation.b((BotLocation) obj3, (Runnable) obj2, (int[]) obj);
                break;
            case 5:
                BotShareSheet.opex_lambda$share$3((File[]) obj3, (m10) obj2, (File) obj);
                break;
            case 6:
                BusinessLinksActivity.k((View) obj3, (EditTextBoldCursor) obj2, (Runnable) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                CaptionsController.a((CaptionsController) obj3, (CaptionsView) obj2, (Boolean) obj);
                break;
            case 8:
                ChannelBoostsController.opex_lambda$userCanBoostChannel$3((ChannelBoostsController.CanApplyBoost) obj3, (Utilities.Callback) obj2, (TLRPC.TL_error) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ChannelColorActivity.x((ChannelColorActivity) obj3, (TLRPC.Chat) obj2, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 10:
                ChannelMonetizationLayout.W((ChannelMonetizationLayout) obj3, (LimitReachedBottomSheet) obj2, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 11:
                ChatActivity.P1((ChatActivity) obj3, (ItemOptions) obj, (RevenueSharingAdsInfoBottomSheet[]) obj2);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChatActivity.Q3((ChatActivity) obj3, (AlertDialog[]) obj2, (TL_stats.TL_statsPollStats) obj);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ChatActivity.k3((ChatActivity) obj3, (MessageObject) obj2, (MessageSuggestionParams) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ChatActivity.i2((ChatActivity) obj3, (QuickRepliesController.QuickReply) obj2, (Long) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ChatActivity.v6((ChatActivity) obj3, (TLRPC.BotInlineResult) obj2, (Long) obj);
                break;
            case 16:
                ChatActivity.C8((ChatActivity) obj3, (zc0) obj2, (Boolean) obj);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((ChatActivityEnterView) obj3).opex_lambda$openAiEditorFor$68((Utilities.Callback) obj2, (CharSequence) obj);
                break;
            case 18:
                ((ChatAttachAlert) obj3).opex_lambda$new$28((ChatActivity) obj2, (MessageSuggestionParams) obj);
                break;
            case 19:
                ((ChatAttachAlertAudioLayout) obj3).opex_lambda$searchGlobal$7((MessagesController) obj2, (Long) obj);
                break;
            case 20:
                ChatAttachAlertQuickRepliesLayout.d((ChatAttachAlertQuickRepliesLayout) obj3, (QuickRepliesController.QuickReply) obj2, (Long) obj);
                break;
            case 21:
                ChatAttachAlertRichLayout.L((ChatAttachAlertRichLayout) obj3, (TL_iv.pageBlockMath) obj2, (String) obj);
                break;
            case 22:
                ChatBackgroundDrawable.a((ChatBackgroundDrawable) obj3, (TLRPC.WallPaper) obj2, (WallpaperBitmapHolder) obj);
                break;
            case 23:
                CommunityCreateActivity.l((CommunityCreateActivity) obj3, (TLRPC.Chat) obj2, (Boolean) obj);
                break;
            case 24:
                CommunityCreateActivity.j((CommunityCreateActivity) obj3, (String) obj2, (Boolean) obj);
                break;
            case 25:
                CommunitySheet.x0((CommunitySheet) obj3, (TLRPC.Chat) obj2, (Boolean) obj);
                break;
            case 26:
                ContentPreviewViewer.o((ContentPreviewViewer) obj3, (BaseFragment) obj2, (Long) obj);
                break;
            case 27:
                DialogsActivity.S2((DialogsActivity) obj3, (Activity) obj2, (Boolean) obj);
                break;
            default:
                ((FolderBottomSheet) obj3).opex_lambda$onJoinButtonClicked$11((ArrayList) obj2, (BaseFragment) obj);
                break;
        }
    }
}
