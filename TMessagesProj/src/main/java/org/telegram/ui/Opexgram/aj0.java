package org.telegram.ui.Opexgram;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.ChatActivityEnterView;

public final /* synthetic */ class aj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ aj0(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.opex_lambda$doneEditingMessage$107();
                break;
            case 1:
                chatActivityEnterView.opex_lambda$onSendLongClick$54();
                break;
            case 2:
                chatActivityEnterView.opex_lambda$onSendLongClick$52();
                break;
            case 3:
                chatActivityEnterView.opex_lambda$openWebViewMenu$40();
                break;
            case 4:
                chatActivityEnterView.opex_lambda$openWebViewMenu$42();
                break;
            case 5:
                chatActivityEnterView.opex_lambda$new$43();
                break;
            case 6:
                chatActivityEnterView.opex_lambda$onSendLongClick$58();
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                chatActivityEnterView.opex_lambda$new$90();
                break;
            case 8:
                chatActivityEnterView.opex_lambda$hideRecordedAudioPanel$96();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                chatActivityEnterView.voiceLiveSync();
                break;
            case 10:
                chatActivityEnterView.setBirthdayHintText();
                break;
            case 11:
                chatActivityEnterView.opex_lambda$sendMessageInternal$99();
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                chatActivityEnterView.opex_lambda$sendMessageInternal$100();
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                chatActivityEnterView.opex_lambda$showCaptionLimitBulletin$105();
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                chatActivityEnterView.opex_lambda$openWebViewMenu$39();
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                chatActivityEnterView.opex_lambda$createSenderSelectView$30();
                break;
            case 16:
                chatActivityEnterView.opex_lambda$createSenderSelectView$31();
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                chatActivityEnterView.opex_lambda$openRichEditorWithHtml$121();
                break;
            case 18:
                chatActivityEnterView.opex_lambda$openRichEditorWithHtml$122();
                break;
            case 19:
                chatActivityEnterView.opex_lambda$aiAlwaysIntercept$76();
                break;
            case 20:
                chatActivityEnterView.sendMessage();
                break;
            case 21:
                chatActivityEnterView.opex_lambda$openWebViewMenu$38();
                break;
            case 22:
                chatActivityEnterView.opex_lambda$sendVoiceAsText$29();
                break;
            case 23:
                chatActivityEnterView.opex_lambda$aiRebuildTo$78();
                break;
            case 24:
                chatActivityEnterView.opex_lambda$aiRebuildTo$79();
                break;
            case 25:
                chatActivityEnterView.opex_lambda$voiceLiveApply$86();
                break;
            case 26:
                chatActivityEnterView.opex_lambda$setFieldFocused$118();
                break;
            case 27:
                chatActivityEnterView.opex_lambda$new$0();
                break;
            case 28:
                chatActivityEnterView.opex_lambda$checkStickresExpandHeight$145();
                break;
            default:
                chatActivityEnterView.updateSlowModeText();
                break;
        }
    }
}
