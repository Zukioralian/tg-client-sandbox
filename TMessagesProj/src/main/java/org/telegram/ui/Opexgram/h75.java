package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

public final class h75 extends FrameLayout {
    public final /* synthetic */ i75 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h75(i75 i75Var, Context context) {
        super(context);
        this.a = i75Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r75 r75Var = this.a.d;
        r75Var.layout(0, 0, r75Var.getMeasuredWidth(), r75Var.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        r75 r75Var = this.a.d;
        r75Var.measure(View.MeasureSpec.makeMeasureSpec(r75Var.x, 1073741824), 0);
        setMeasuredDimension(0, 0);
    }
}
