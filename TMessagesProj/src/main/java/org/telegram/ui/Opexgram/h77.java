package org.telegram.ui.Opexgram;
import android.view.WindowInsets;

public final class h77 extends g77 {
    public static final l77 s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = l77.h(null, windowInsets);
    }

    public h77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var, windowInsets);
    }

    @Override // g77, c77, i77
    public ml2 f(int i) {
        return ml2.c(this.c.getInsets(k77.a(i)));
    }

    @Override // g77, c77, i77
    public ml2 g(int i) {
        return ml2.c(this.c.getInsetsIgnoringVisibility(k77.a(i)));
    }

    @Override // g77, c77, i77
    public boolean p(int i) {
        return this.c.isVisible(k77.a(i));
    }
}
