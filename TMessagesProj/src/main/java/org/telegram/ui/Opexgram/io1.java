package org.telegram.ui.Opexgram;
import android.text.InputFilter;
import android.widget.TextView;

public final class io1 extends pl8 {
    public final ho1 a;

    public io1(TextView textView) {
        this.a = new ho1(textView);
    }

    @Override // pl8
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(sn1.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // pl8
    public final void b(boolean z) {
        if (sn1.j != null) {
            this.a.b(z);
        }
    }

    @Override // pl8
    public final void c(boolean z) {
        boolean z2 = sn1.j != null;
        ho1 ho1Var = this.a;
        if (z2) {
            ho1Var.c(z);
        } else {
            ho1Var.c = z;
        }
    }
}
