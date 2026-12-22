package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

public final /* synthetic */ class wm1 implements Utilities.Callback0Return {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ wm1(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    public final Object run() {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                return editTextBoldCursor.getResourcesProvider();
            default:
                return Boolean.valueOf(editTextBoldCursor.shouldShowQuoteButton());
        }
    }
}
