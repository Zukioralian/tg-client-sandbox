package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class h3 extends ClickableSpan {
    public final int a;
    public final n3 b;
    public final int c;

    public h3(int i, n3 n3Var, int i2) {
        this.a = i;
        this.b = n3Var;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.a.performAction(this.c, bundle);
    }
}
