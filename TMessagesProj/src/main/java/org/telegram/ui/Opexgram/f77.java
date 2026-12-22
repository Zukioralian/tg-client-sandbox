package org.telegram.ui.Opexgram;
import android.view.WindowInsets;

public class f77 extends e77 {
    public ml2 o;
    public ml2 p;
    public ml2 q;

    public f77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // i77
    public ml2 h() {
        ml2 ml2Var = this.p;
        if (ml2Var != null) {
            return ml2Var;
        }
        ml2 c = ml2.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // i77
    public ml2 j() {
        ml2 ml2Var = this.o;
        if (ml2Var != null) {
            return ml2Var;
        }
        ml2 c = ml2.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // i77
    public ml2 l() {
        ml2 ml2Var = this.q;
        if (ml2Var != null) {
            return ml2Var;
        }
        ml2 c = ml2.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // c77, i77
    public l77 m(int i, int i2, int i3, int i4) {
        return l77.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // d77, i77
    public void s(ml2 ml2Var) {
    }
}
