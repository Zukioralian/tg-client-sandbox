package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.WindowInsets;

public class g77 extends f77 {
    public static final l77 r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = l77.h(null, windowInsets);
    }

    public g77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var, windowInsets);
    }

    @Override // c77, i77
    public ml2 f(int i) {
        return ml2.c(this.c.getInsets(j77.a(i)));
    }

    @Override // c77, i77
    public ml2 g(int i) {
        return ml2.c(this.c.getInsetsIgnoringVisibility(j77.a(i)));
    }

    @Override // c77, i77
    public boolean p(int i) {
        return this.c.isVisible(j77.a(i));
    }

    @Override // c77, i77
    public final void d(View view) {
    }
}
