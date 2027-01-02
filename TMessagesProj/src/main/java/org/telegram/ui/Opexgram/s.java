package org.telegram.ui.Opexgram;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TagEditCell;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.PollCreateActivity;

/* loaded from: classes2.dex */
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
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 2:
                GroupCallActivity.opex_lambda$makeFocusable$7(editTextBoldCursor);
                break;
            case 3:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 4:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 5:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 6:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 7:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 8:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 9:
                PollCreateActivity.opex_lambda$onBecomeFullyVisible$0(editTextBoldCursor);
                break;
            case 10:
                AndroidUtilities.showKeyboard(editTextBoldCursor);
                break;
            case 11:
                StickersAlert.opex_lambda$showNameEnterAlert$39(editTextBoldCursor);
                break;
            default:
                TagEditCell.opex_lambda$showSheet$5(editTextBoldCursor);
                break;
        }
    }
}
