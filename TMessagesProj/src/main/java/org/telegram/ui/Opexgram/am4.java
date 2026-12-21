package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class am4 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gm4 c;

    public am4(gm4 gm4Var, int i, int i2) {
        this.c = gm4Var;
        this.a = i;
        this.b = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gm4 gm4Var = this.c;
        if (gm4Var.z != animator) {
            return;
        }
        gm4Var.z = null;
        gm4Var.f(this.a, this.b);
    }
}
