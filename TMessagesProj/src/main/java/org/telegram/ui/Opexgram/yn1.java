package org.telegram.ui.Opexgram;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

public final class yn1 implements InputFilter {
    public final TextView a;
    public xn1 b;

    public yn1(TextView textView) {
        this.a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r1 != 3) goto L24;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.a;
        if (!textView.isInEditMode()) {
            int b = sn1.a().b();
            if (b != 0) {
                if (b == 1) {
                    if ((i4 != 0 || i3 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        return sn1.a().e(charSequence, 0, charSequence.length());
                    }
                }
            }
            sn1 a = sn1.a();
            xn1 xn1Var = this.b;
            if (xn1Var == null) {
                xn1Var = new xn1(textView, this);
                this.b = xn1Var;
            }
            a.f(xn1Var);
            return charSequence;
        }
        return charSequence;
    }
}
