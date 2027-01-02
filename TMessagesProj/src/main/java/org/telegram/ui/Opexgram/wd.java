package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;

import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.CalendarActivity;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.EmojiAnimationsOverlay;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.BotInvite;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;

public final /* synthetic */ class wd implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wd(ArrayList arrayList, String str) {
        this.a = (byte) 3;
        this.c = arrayList;
        this.b = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((AnimatedEmojiDrawable.EmojiDocumentFetcher) obj2).opex_lambda$loadFromServer$6((ArrayList) obj, tLObject, tL_error);
                break;
            case 1:
                ((AudioPlayerAlert) obj2).opex_lambda$onSubItemClick$21((AlertDialog) obj, tLObject, tL_error);
                break;
            case 2:
                BoostRepository.opex_lambda$loadChatParticipants$41((MessagesController) obj2, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 3:
                BotInvite.c((ArrayList) obj, (String) obj2, tLObject, tL_error);
                break;
            case 4:
                BotStarsActivity.E((BotStarsActivity) obj2, (Context) obj, tLObject, tL_error);
                break;
            case 5:
                BotVerifySheet.c((boolean[]) obj2, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 6:
                BusinessLinksController.f((BusinessLinksController) obj2, (TL_account.TL_businessChatLink) obj, tLObject, tL_error);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                CalendarActivity.g((Calendar) obj, tLObject, tL_error, (CalendarActivity) obj2);
                break;
            case 8:
                ChannelAffiliateProgramsFragment.Q((ChannelAffiliateProgramsFragment) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ChannelColorActivity.ThemeChooser.e((ChannelColorActivity.ThemeChooser) obj2, (Theme.ThemeInfo) obj, tLObject, tL_error);
                break;
            case 10:
                ChannelMonetizationLayout.t((ChannelMonetizationLayout) obj2, (Context) obj, tLObject, tL_error);
                break;
            case 11:
                ChatActivity.Q2((ChatActivity) obj2, (TLRPC.messages_Messages) obj, tLObject, tL_error);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChatActivity.e3((ChatActivity) obj2, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ChatActivity.Y5((ChatActivity) obj2, (TLRPC.TL_messages_sendScheduledMessages) obj, tLObject, tL_error);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ChatActivity.D8((MessagesStorage) obj, tLObject, tL_error, (ChatActivity) obj2);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((ChatAttachAlert) obj2).opex_lambda$onLongClickBotButton$43((TLRPC.TL_attachMenuBot) obj, tLObject, tL_error);
                break;
            case 16:
                ChatEditActivity.g0((ChatEditActivity) obj2, (TL_bots.setBotInfo) obj, tLObject, tL_error);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                fo0 fo0Var = (fo0) obj2;
                fo0Var.c.postRunnable(new l(fo0Var, (eo0) obj, tLObject, tL_error, (byte) 24));
                break;
            case 18:
                ChatLinkActivity.i((ChatLinkActivity) obj2, (AlertDialog[]) obj, tLObject, tL_error);
                break;
            case 19:
                ChatRightsEditActivity.A(tLObject, tL_error, (ChatRightsEditActivity) obj2, (TwoStepVerificationActivity) obj);
                break;
            case 20:
                ((ChatThemeBottomSheet.Adapter) obj2).opex_lambda$parseTheme$1((Theme.ThemeInfo) obj, tLObject, tL_error);
                break;
            case 21:
                ChatbotSheet.r0((ChatbotSheet) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 22:
                ConnectionsManager.g((Executor) obj2, (Utilities.Callback2) obj, tLObject, tL_error);
                break;
            case 23:
                ContactsController.A((ContactsController) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 24:
                ContactsController.O((ContactsController) obj2, (TLRPC.User) obj, tLObject, tL_error);
                break;
            case 25:
                ContactsController.q((ContactsController) obj2, (SharedPreferences.Editor) obj, tLObject, tL_error);
                break;
            case 26:
                EmojiAnimationsOverlay.c((EmojiAnimationsOverlay) obj2, (MessageObject) obj, tLObject, tL_error);
                break;
            case 27:
                FilterCreateActivity.x((FilterCreateActivity) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case 28:
                FiltersSetupActivity.m((FiltersSetupActivity) obj2, (TLRPC.TL_messages_toggleDialogFilterTags) obj, tLObject, tL_error);
                break;
            default:
                ((FolderBottomSheet) obj2).opex_lambda$onJoinButtonClicked$18((Utilities.Callback) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ wd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
