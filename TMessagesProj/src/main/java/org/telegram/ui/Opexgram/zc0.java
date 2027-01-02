package org.telegram.ui.Opexgram;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.ThanosEffect;
import org.telegram.ui.Stories.recorder.HintView2;

public final /* synthetic */ class zc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zc0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ChannelCreateActivity) obj2).opex_lambda$checkUserName$24((String) obj);
                break;
            case 1:
                ((ChannelMonetizationLayout) obj2).opex_lambda$initLevel$31((TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 2:
                ((ChannelMonetizationLayout) obj2).opex_lambda$loadStarsStats$27((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 3:
                ((ChatActionCell) obj2).opex_lambda$openPremiumGiftChannel$4((TLRPC.TL_messageActionGiftCode) obj);
                break;
            case 4:
                ((ChatActionCell) obj2).opex_lambda$didPressCustomBotButton$12((BaseFragment) obj);
                break;
            case 5:
                ChatActionCell.opex_lambda$didPressCustomBotButton$10((BaseFragment) obj2, (TLRPC.TL_error) obj);
                break;
            case 6:
                ((ChatActivity) obj2).opex_lambda$getChatThanosEffect$451((ThanosEffect[]) obj);
                break;
            case 7:
                ((ChatActivity) obj2).opex_lambda$showBotMessageHint$91((HintView2) obj);
                break;
            case 8:
                ((ChatActivity) obj2).opex_lambda$showBotMessageHint$92((ChatMessageCell) obj);
                break;
            case 9:
                ((ChatActivity) obj2).opex_lambda$processInlineBotWebView$144((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 10:
                ((ChatActivity) obj2).opex_lambda$didPressTonAddress$471((TLRPC.User[]) obj);
                break;
            case 11:
                ((ChatActivity) obj2).opex_lambda$showSidebarMenu$105((ItemOptions) obj);
                break;
            case 12:
                ((ChatActivity) obj2).opex_lambda$openDiscussionMessageChat$428((vh0) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((ChatActivity) obj2).opex_lambda$didLongPressCard$476((TLRPC.TL_bankCardOpenUrl) obj);
                break;
            case 14:
                ((ChatActivity) obj2).opex_lambda$processSelectedOption$393((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 15:
                ((ChatActivity) obj2).opex_lambda$processSelectedOption$394((TLRPC.TL_error) obj);
                break;
            case 16:
                ((ChatActivity) obj2).opex_lambda$loadFullRichMessage$438((int[]) obj);
                break;
            case 17:
                ((ChatActivity) obj2).opex_lambda$openSearchWithChat$416((TLRPC.Chat) obj);
                break;
            case 18:
                ChatActivity.opex_lambda$requestLinkPreview$166((m33) obj2, (Utilities.Callback2) obj);
                break;
            case 19:
                ChatActivity.opex_lambda$requestLinkPreview$164((Utilities.Callback2) obj2, (TLRPC.WebPage) obj);
                break;
            case 20:
                ((ChatActivity) obj2).opex_lambda$hideTagSelector$114((ReactionsContainerLayout) obj);
                break;
            case 21:
                ChatActivityEnterView.R0((ChatActivityEnterView) obj2, (aj0) obj);
                break;
            case 22:
                ChatActivityEnterView.w((ChatActivityEnterView) obj2, (TLRPC.TL_document) obj);
                break;
            case 23:
                ChatActivityEnterView.P0((ChatActivityEnterView) obj2, (pj0) obj);
                break;
            case 24:
                ChatActivityEnterView.v((ChatActivityEnterView) obj2, (ItemOptions) obj);
                break;
            case 25:
                ChatActivityEnterView.J1((ChatActivityEnterView) obj2, (CharSequence) obj);
                break;
            case 26:
                ChatActivityEnterView.ControlsView.f((ChatActivityEnterView.ControlsView) obj2, (uh0) obj);
                break;
            case 27:
                ChatAttachAlert.P0((ChatAttachAlert) obj2, (HintView2) obj);
                break;
            case 28:
                ChatAttachAlert.z0((ChatAttachAlert) obj2, (ChatActivity) obj);
                break;
            default:
                ChatAttachAlert.l1((ChatAttachAlert) obj2, (EditTextBoldCursor) obj);
                break;
        }
    }
}
