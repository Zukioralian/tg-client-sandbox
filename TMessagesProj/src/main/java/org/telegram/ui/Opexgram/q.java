package org.telegram.ui.Opexgram;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NewsLanguageMenu;

public final /* synthetic */ class q implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;

    public /* synthetic */ q(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean lambda$onToLangMenu$30;
        boolean lambda$show$0;
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                lambda$onToLangMenu$30 = AIEditorAlert.lambda$onToLangMenu$30(editTextBoldCursor, textView, i, keyEvent);
                return lambda$onToLangMenu$30;
            default:
                lambda$show$0 = NewsLanguageMenu.lambda$show$0(editTextBoldCursor, textView, i, keyEvent);
                return lambda$show$0;
        }
    }
}
