package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

public final class wn1 extends InputConnectionWrapper {
    public final EditText a;
    public final dc9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn1(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        dc9 dc9Var = new dc9((byte) 17);
        this.a = editText;
        this.b = dc9Var;
        if (sn1.j != null) {
            sn1 a = sn1.a();
            if (a.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            wv wvVar = a.e;
            wvVar.getClass();
            Bundle bundle = editorInfo.extras;
            xu3 xu3Var = (xu3) ((ir5) wvVar.c).b;
            int a2 = xu3Var.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", a2 != 0 ? xu3Var.b.getInt(a2 + xu3Var.a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return ni3.t(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return ni3.t(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
