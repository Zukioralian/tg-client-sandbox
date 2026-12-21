package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class ak4 extends AnimatorListenerAdapter {
    public final /* synthetic */ float a;
    public final /* synthetic */ dk4 b;

    public ak4(dk4 dk4Var, float f) {
        this.b = dk4Var;
        this.a = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        dk4 dk4Var = this.b;
        if (dk4Var.q == animator) {
            dk4Var.q = null;
            float f = dk4Var.n;
            float f2 = this.a;
            if (f != f2) {
                dk4Var.n = f2;
                dk4Var.f();
            }
            dk4Var.n = 0.0f;
            dk4Var.p = false;
            for (ck4 ck4Var : dk4Var.b) {
                if (ck4Var != null) {
                    ck4Var.d = null;
                }
            }
            dk4Var.f();
        }
    }
}
