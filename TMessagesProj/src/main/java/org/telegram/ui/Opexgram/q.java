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
        boolean opex_lambda$onToLangMenu$30;
        boolean opex_lambda$show$0;
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                opex_lambda$onToLangMenu$30 = AIEditorAlert.opex_lambda$onToLangMenu$30(editTextBoldCursor, textView, i, keyEvent);
                return opex_lambda$onToLangMenu$30;
            default:
                opex_lambda$show$0 = NewsLanguageMenu.opex_lambda$show$0(editTextBoldCursor, textView, i, keyEvent);
                return opex_lambda$show$0;
        }
    }
}
