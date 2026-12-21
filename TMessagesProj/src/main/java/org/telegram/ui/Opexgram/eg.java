package org.telegram.ui.Opexgram;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

public final class eg {
    public final TextView a;
    public final w72 b;

    public eg(TextView textView) {
        this.a = textView;
        this.b = new w72(textView);
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, w75.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            c(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z) {
        ((pl8) this.b.b).b(z);
    }

    public final void c(boolean z) {
        ((pl8) this.b.b).c(z);
    }
}
