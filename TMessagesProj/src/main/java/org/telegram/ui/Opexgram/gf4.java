package org.telegram.ui.Opexgram;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;

public final class gf4 extends FrameLayout {
    public final /* synthetic */ if4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf4(if4 if4Var, Context context) {
        super(context);
        this.a = if4Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, 0);
        int measuredWidth = getMeasuredWidth();
        if4 if4Var = this.a;
        setMeasuredDimension(measuredWidth, if4Var.l.getMeasuredHeight() + Math.round((1.0f - if4Var.p) * AndroidUtilities.dp(50.0f)) + if4Var.c.getMeasuredHeight());
    }
}
