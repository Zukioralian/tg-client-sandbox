package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class ft1 extends AnimatorListenerAdapter {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ht1 c;

    public ft1(ht1 ht1Var, float f, float f2) {
        this.c = ht1Var;
        this.a = f;
        this.b = f2;
    }

    public final void a() {
        ht1 ht1Var = this.c;
        if (ht1Var.h) {
            ht1Var.d(this.a + this.b, 1.0f);
            if (ht1Var.h) {
                ht1Var.h = false;
            }
            ht1Var.b.onFactorChangeFinished(ht1Var.a, ht1Var.f, ht1Var);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
