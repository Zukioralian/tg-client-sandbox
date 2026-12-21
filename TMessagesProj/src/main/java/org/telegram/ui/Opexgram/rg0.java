package org.telegram.ui.Opexgram;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ChatActivity;

public final /* synthetic */ class rg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ rg0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.lambda$processSelectedOption$378();
                break;
            case 1:
                chatActivity.lambda$new$198();
                break;
            case 2:
                chatActivity.lambda$processSelectedOption$396();
                break;
            case 3:
                chatActivity.lambda$new$231();
                break;
            case 4:
                chatActivity.lambda$processSelectedOption$364();
                break;
            case 5:
                chatActivity.onBottomItemsVisibilityChanged();
                break;
            case 6:
                chatActivity.lambda$removeKeyboardPositionBeforeTransition$241();
                break;
            case 7:
                chatActivity.lambda$scrollToLastMessage$176();
                break;
            case 8:
                chatActivity.updateBottomOverlay();
                break;
            case 9:
                chatActivity.lambda$onPageDownClicked$125();
                break;
            case 10:
                chatActivity.checkEditTimer();
                break;
            case 11:
                chatActivity.lambda$onGetDebugItems$5();
                break;
            case 12:
                chatActivity.lambda$onGetDebugItems$6();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                chatActivity.lambda$searchLinks$156();
                break;
            case 14:
                chatActivity.lambda$searchLinks$157();
                break;
            case 15:
                chatActivity.lambda$createView$51();
                break;
            case 16:
                chatActivity.lambda$showSidebarMenu$104();
                break;
            case 17:
                chatActivity.lambda$showNoSoundHintForCell$151();
                break;
            case 18:
                chatActivity.pollAddOptionModeToggleEmoji();
                break;
            case 19:
                chatActivity.pollAddOptionModeClose();
                break;
            case 20:
                chatActivity.lambda$createMenu$304();
                break;
            case 21:
                chatActivity.lambda$createMenu$305();
                break;
            case 22:
                chatActivity.lambda$createMenu$337();
                break;
            case 23:
                chatActivity.closeMenu();
                break;
            case 24:
                chatActivity.opexgramPageUp();
                break;
            case 25:
                chatActivity.lambda$createMenu$334();
                break;
            case 26:
                chatActivity.lambda$createMenu$331();
                break;
            case 27:
                chatActivity.lambda$createMenu$325();
                break;
            case 28:
                chatActivity.lambda$deleteHistory$4();
                break;
            default:
                chatActivity.lambda$createMenu$339();
                break;
        }
    }
}
