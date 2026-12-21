package org.telegram.ui.Opexgram;
import android.view.ViewTreeObserver;

public final class sz1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ tz1 a;

    public sz1(tz1 tz1Var) {
        this.a = tz1Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        tz1 tz1Var = this.a;
        wz1 wz1Var = tz1Var.h;
        if (wz1Var == null || !wz1Var.n()) {
            return true;
        }
        tz1Var.requestLayout();
        return false;
    }
}
