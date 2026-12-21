package org.telegram.ui.Opexgram;
import android.widget.EditText;
import java.lang.ref.WeakReference;

public final class jo1 extends pn1 {
    public final WeakReference a;

    public jo1(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // pn1
    public final void a() {
        ko1.a((EditText) this.a.get(), 1);
    }
}
