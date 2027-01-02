package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.Forum.ForumUtilities;
import org.telegram.ui.WidgetConformanceActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class li0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ li0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$createMenu$327();
                break;
            case 1:
                chatActivity.opex_lambda$createMenu$311();
                break;
            case 2:
                chatActivity.opex_lambda$deleteHistory$2();
                break;
            case 3:
                chatActivity.opex_lambda$createView$21();
                break;
            case 4:
                chatActivity.opex_lambda$processLoadedDiscussionMessage$420();
                break;
            case 5:
                chatActivity.finishFragment();
                break;
            case 6:
                chatActivity.opex_lambda$updateMessagesVisiblePart$178();
                break;
            case 7:
                chatActivity.opex_lambda$createView$89();
                break;
            case 8:
                chatActivity.opex_lambda$createView$27();
                break;
            case 9:
                chatActivity.opex_lambda$onFragmentCreate$18();
                break;
            case 10:
                chatActivity.opex_lambda$updateMessagesVisiblePart$181();
                break;
            case 11:
                chatActivity.checkSavedMessagesTagHint();
                break;
            case 12:
                chatActivity.checkBotMessageHint();
                break;
            case 13:
                chatActivity.resetProgressDialogLoading();
                break;
            case 14:
                ForumUtilities.opex_lambda$switchAllFragmentsInStackToForum$0(chatActivity);
                break;
            default:
                WidgetConformanceActivity.opex_lambda$openProfile$0(chatActivity);
                break;
        }
    }
}
