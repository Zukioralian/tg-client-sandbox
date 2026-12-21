package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TagEditCell;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.PollCreateActivity;
import org.telegram.ui.Stars.StarsIntroActivity;

public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ s(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.hideKeyboard(editTextBoldCursor);
                break;
            case 1:
                ChatActivity.W1(editTextBoldCursor);
                break;
            case 2:
                GroupCallActivity.z0(editTextBoldCursor);
                break;
            case 3:
                GroupCallActivity.A1(editTextBoldCursor);
                break;
            case 4:
                GroupCallActivity.m0(editTextBoldCursor);
                break;
            case 5:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 6:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 8:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                PollCreateActivity.e(editTextBoldCursor);
                break;
            case 10:
                StarsIntroActivity.a1(editTextBoldCursor);
                break;
            case 11:
                StickersAlert.lambda$showNameEnterAlert$39(editTextBoldCursor);
                break;
            default:
                TagEditCell.lambda$showSheet$5(editTextBoldCursor);
                break;
        }
    }
}
