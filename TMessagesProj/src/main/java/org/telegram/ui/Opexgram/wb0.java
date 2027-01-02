package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.view.View;

import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.AnimationNotificationsLocker;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.tlutils.AmountUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.recyclerview.ChatListItemAnimator;
import org.telegram.utils.code.highlight.CodeHighlighting;
import org.telegram.utils.code.highlight.PrismaHighlightingService;

import androidx.recyclerview.widget.RecyclerView;
public final /* synthetic */ class wb0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wb0(ChatActivity chatActivity, TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        this.a = (byte) 9;
        this.b = chatActivity;
        this.d = user;
        this.c = emojiStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChannelAffiliateProgramsFragment.F((ChannelAffiliateProgramsFragment) obj3, (TL_payments.connectedBotStarRef) obj2, (TLRPC.User) obj);
                break;
            case 1:
                ChannelAffiliateProgramsFragment.T((ChannelAffiliateProgramsFragment) obj3, (TLObject) obj2, (AlertDialog) obj);
                break;
            case 2:
                ChannelBoostsController.a((Utilities.Callback) obj2, (TLObject) obj3, (TLRPC.TL_error) obj);
                break;
            case 3:
                ((ChannelColorActivity.ThemeChooser) obj3).opex_lambda$parseTheme$3((TLObject) obj2, (Theme.ThemeInfo) obj);
                break;
            case 4:
                ((ChannelCreateActivity) obj3).opex_lambda$generateLink$13((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 5:
                ChannelMonetizationLayout.opex_lambda$new$0((BaseFragment) obj3, (Context) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 6:
                ((ChannelMonetizationLayout) obj3).opex_lambda$new$13((TLObject) obj2, (Context) obj);
                break;
            case 7:
                ((ChatActionCell) obj3).opex_lambda$openGramTransaction$7((TL_wallet.walletTransaction) obj2, (pe0) obj);
                break;
            case 8:
                ((ChatActionCell) obj3).opex_lambda$openPremiumGiftPreview$5((TLRPC.TL_premiumGiftOption) obj2, (String) obj);
                break;
            case 9:
                ((ChatActivity) obj3).opex_lambda$updateTopPanel$273((TLRPC.User) obj, (TLRPC.EmojiStatus) obj2);
                break;
            case 10:
                ((ChatActivity) obj3).opex_lambda$didLongPressLink$454((MessageObject) obj2, (CharacterStyle) obj);
                break;
            case 11:
                ((ChatActivity) obj3).opex_lambda$didPressPhoneNumber$510((TLRPC.TL_contact) obj2, (q20) obj);
                break;
            case 12:
                ((ChatActivity) obj3).opex_lambda$processSelectedOption$402((TLRPC.SuggestedPost) obj2, (MessageObject) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ChatActivity) obj3).opex_lambda$checkStarsNeedSheet$404((AmountUtils.Amount) obj2, (Runnable) obj);
                break;
            case 14:
                ((ChatActivity) obj3).opex_lambda$openAttachBotLayout$250((TLObject) obj2, (TLRPC.User) obj);
                break;
            case 15:
                ((ChatActivity) obj3).opex_lambda$didPressPhoneNumber$507((ScrimOptions) obj2, (TLRPC.User) obj);
                break;
            case 16:
                ((ChatActivity) obj3).opex_lambda$didPressPhoneNumber$496((ItemOptions) obj2, (String) obj);
                break;
            case 17:
                ((ChatActivity) obj3).opex_lambda$processSelectedOption$388((TLRPC.TL_error) obj2, (TLRPC.TL_messages_editMessage) obj);
                break;
            case 18:
                ((ChatActivity) obj3).opex_lambda$onFragmentCreate$14((MessagesStorage) obj2, (CountDownLatch) obj);
                break;
            case 19:
                ChatAttachAlert.w0((ChatAttachAlert) obj3, (AnimationNotificationsLocker) obj2, (BottomSheet.BottomSheetDelegateInterface) obj);
                break;
            case 20:
                ChatAttachAlertRichLayout.r((String) obj3, (String[]) obj2, (Utilities.Callback2) obj);
                break;
            case 21:
                ((ChatEditActivity) obj3).opex_lambda$loadLinksCount$0((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 22:
                ((sp0) obj3).f((File) obj, (String) obj2);
                break;
            case 23:
                ChatListItemAnimator.m((ChatListItemAnimator) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 24:
                ChatListItemAnimator.k((ChatListItemAnimator) obj3, (View) obj2, (RecyclerView.ViewHolder) obj);
                break;
            case 25:
                ChatThemeBottomSheet.Adapter.a((ChatThemeBottomSheet.Adapter) obj3, (TLObject) obj2, (Theme.ThemeInfo) obj);
                break;
            case 26:
                ((ChatUsersActivity) obj3).opex_lambda$loadChatParticipants$31((ArrayList) obj2, (ArrayList) obj);
                break;
            case 27:
                ((ChatbotSheet) obj3).opex_lambda$new$5((TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj);
                break;
            case 28:
                CodeHighlighting.d((Spannable) obj3, (Runnable) obj, (PrismaHighlightingService.Result) obj2);
                break;
            default:
                CodeHighlighting.g((SpannableString) obj3, (Utilities.Callback) obj, (PrismaHighlightingService.Result) obj2);
                break;
        }
    }

    public /* synthetic */ wb0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
