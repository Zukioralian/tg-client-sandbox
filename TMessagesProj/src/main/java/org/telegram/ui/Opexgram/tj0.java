package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* loaded from: classes2.dex */
public final /* synthetic */ class tj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tj0(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                chatActivityEnterView.lambda$showPopup$140();
                break;
            case 1:
                chatActivityEnterView.updateAiAlways();
                break;
            case 2:
                chatActivityEnterView.lambda$showSendSuggestionHint$127();
                break;
            case 3:
                chatActivityEnterView.lambda$onResume$95();
                break;
            case 4:
                chatActivityEnterView.lambda$new$1();
                break;
            case 5:
                chatActivityEnterView.lambda$saveBusinessLink$106();
                break;
            case 6:
                chatActivityEnterView.lambda$didReceivedNotification$144();
                break;
            case 7:
                chatActivityEnterView.lambda$openRichEditor$119();
                break;
            case 8:
                chatActivityEnterView.lambda$openRichEditor$120();
                break;
            case 9:
                chatActivityEnterView.lambda$onPause$94();
                break;
            case 10:
                chatActivityEnterView.lambda$onSendLongClick$55();
                break;
            case 11:
                chatActivityEnterView.askAi();
                break;
            case 12:
                chatActivityEnterView.lambda$onSendLongClick$56();
                break;
            case 13:
                chatActivityEnterView.lambda$onSendLongClick$57();
                break;
            case 14:
                chatActivityEnterView.lambda$onSendLongClick$59();
                break;
            case 15:
                chatActivityEnterView.lambda$onSendLongClick$53();
                break;
            case 16:
                chatActivityEnterView.openRichEditorWithoutFormatting();
                break;
            case 17:
                chatActivityEnterView.lambda$sendMessage$97();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                chatActivityEnterView.lambda$dictRecordingEndUi$88();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                chatActivityEnterView.lambda$showTopView$92();
                break;
            case 20:
                chatActivityEnterView.openWebViewMenu();
                break;
            case 21:
                chatActivityEnterView.earlyClipReturn();
                break;
            case 22:
                chatActivityEnterView.lambda$openRichEditorWithoutFormatting$123();
                break;
            case 23:
                chatActivityEnterView.lambda$openRichEditorWithoutFormatting$124();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                chatActivityEnterView.startVoiceTranscription();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                chatActivityEnterView.lambda$checkBirthdayHint$126();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                chatActivityEnterView.lambda$new$28();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                chatActivityEnterView.aiEndFlow();
                break;
            default:
                int i = ChatActivityEnterView.ControlsView.a;
                chatActivityEnterView.dictUpdateControlsShift();
                break;
        }
    }
}
