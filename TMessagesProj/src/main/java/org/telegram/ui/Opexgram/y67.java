package org.telegram.ui.Opexgram;
import android.view.WindowInsets;

public class y67 extends b77 {
    public final WindowInsets.Builder c;

    public y67(l77 l77Var) {
        super(l77Var);
        WindowInsets g = l77Var.g();
        this.c = g != null ? oe0.l(g) : oe0.k();
    }

    @Override // b77
    public l77 b() {
        a();
        l77 h = l77.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // b77
    public void d(ml2 ml2Var) {
        this.c.setMandatorySystemGestureInsets(ml2Var.d());
    }

    @Override // b77
    public void e(ml2 ml2Var) {
        this.c.setStableInsets(ml2Var.d());
    }

    @Override // b77
    public void f(ml2 ml2Var) {
        this.c.setSystemGestureInsets(ml2Var.d());
    }

    @Override // b77
    public void g(ml2 ml2Var) {
        this.c.setSystemWindowInsets(ml2Var.d());
    }

    @Override // b77
    public void h(ml2 ml2Var) {
        this.c.setTappableElementInsets(ml2Var.d());
    }

    public y67() {
        this.c = oe0.k();
    }
}
