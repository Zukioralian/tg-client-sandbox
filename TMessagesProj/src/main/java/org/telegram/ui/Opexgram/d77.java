package org.telegram.ui.Opexgram;
import android.view.WindowInsets;

public class d77 extends c77 {
    public ml2 n;

    public d77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var, windowInsets);
        this.n = null;
    }

    @Override // i77
    public l77 b() {
        return l77.h(null, this.c.consumeStableInsets());
    }

    @Override // i77
    public l77 c() {
        return l77.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // i77
    public final ml2 i() {
        ml2 ml2Var = this.n;
        if (ml2Var != null) {
            return ml2Var;
        }
        WindowInsets windowInsets = this.c;
        ml2 b = ml2.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // i77
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // i77
    public void s(ml2 ml2Var) {
        this.n = ml2Var;
    }
}
