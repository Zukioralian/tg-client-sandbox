package org.telegram.ui.Opexgram;
import android.text.Editable;

public final class vn1 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile vn1 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new ix5(charSequence, cls) : super.newEditable(charSequence);
    }
}
