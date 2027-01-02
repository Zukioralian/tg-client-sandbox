package org.telegram.ui.Opexgram;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.DialogsActivity;

public final /* synthetic */ class ng1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DialogsActivity b;

    public /* synthetic */ ng1(DialogsActivity dialogsActivity, byte b) {
        this.a = b;
        this.b = dialogsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        DialogsActivity dialogsActivity = this.b;
        switch (b) {
            case 0:
                dialogsActivity.opex_lambda$checkEmailConfig$168();
                break;
            case 1:
                dialogsActivity.opex_lambda$checkEmailConfig$169();
                break;
            case 2:
                dialogsActivity.opex_lambda$openStoriesRecorder$167();
                break;
            case 3:
                dialogsActivity.opex_lambda$updateDialogsHint$63();
                break;
            case 4:
                dialogsActivity.opex_lambda$setDialogsListFrozen$136();
                break;
            case 5:
                dialogsActivity.opex_lambda$updateDialogsHint$61();
                break;
            case 6:
                dialogsActivity.opex_lambda$showChatPreview$108();
                break;
            case 7:
                dialogsActivity.opex_lambda$showFiltersHint$135();
                break;
            case 8:
                dialogsActivity.opex_lambda$updateDialogsHint$59();
                break;
            case 9:
                dialogsActivity.opex_lambda$updateDialogsHint$53();
                break;
            case 10:
                dialogsActivity.opex_lambda$openSetAvatar$165();
                break;
            case 11:
                dialogsActivity.opex_lambda$checkAnimationFinished$111();
                break;
            case 12:
                dialogsActivity.opex_lambda$createView$5();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                dialogsActivity.opex_lambda$createView$22();
                break;
            case 14:
                dialogsActivity.opex_lambda$showItemOptions$170();
                break;
            case 15:
                dialogsActivity.opex_lambda$showItemOptions$180();
                break;
            case 16:
                dialogsActivity.opex_lambda$showItemOptions$186();
                break;
            case 17:
                dialogsActivity.opex_lambda$showItemOptions$171();
                break;
            case 18:
                dialogsActivity.opex_lambda$showItemOptions$172();
                break;
            case 19:
                dialogsActivity.opex_lambda$showItemOptions$173();
                break;
            case 20:
                dialogsActivity.showArchiveHelp();
                break;
            case 21:
                dialogsActivity.opex_lambda$createView$23();
                break;
            case 22:
                dialogsActivity.opex_lambda$showItemOptions$175();
                break;
            case 23:
                dialogsActivity.opex_lambda$showItemOptions$176();
                break;
            case 24:
                dialogsActivity.opex_lambda$showItemOptions$177();
                break;
            case 25:
                dialogsActivity.opex_lambda$showItemOptions$178();
                break;
            case 26:
                dialogsActivity.opex_lambda$showItemOptions$179();
                break;
            case 27:
                dialogsActivity.opex_lambda$onSendLongClick$151();
                break;
            case 28:
                dialogsActivity.opex_lambda$onSendLongClick$152();
                break;
            default:
                dialogsActivity.updateOpexgramUpdateHint();
                break;
        }
    }
}
