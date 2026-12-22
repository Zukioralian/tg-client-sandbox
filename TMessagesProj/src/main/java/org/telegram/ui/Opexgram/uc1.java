package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;


import androidx.recyclerview.widget.RecyclerView;
public final class uc1 extends AnimatorListenerAdapter {
    public final /* synthetic */ RecyclerView.ViewHolder a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;
    public final /* synthetic */ yc1 f;

    public uc1(yc1 yc1Var, RecyclerView.ViewHolder qVar, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f = yc1Var;
        this.a = qVar;
        this.b = i;
        this.c = view;
        this.d = i2;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.b;
        View view = this.c;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        this.e.setListener(null);
        yc1 yc1Var = this.f;
        RecyclerView.ViewHolder qVar = this.a;
        yc1Var.onMoveAnimationUpdate(qVar);
        runnable = yc1Var.animationUpdatesListener;
        if (runnable != null) {
            runnable2 = yc1Var.animationUpdatesListener;
            runnable2.run();
        }
        yc1Var.dispatchMoveFinished(qVar);
        yc1Var.mMoveAnimations.remove(qVar);
        yc1Var.dispatchFinishedWhenDone();
        yc1Var.afterAnimateMoveImpl(qVar);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f.dispatchMoveStarting(this.a);
    }
}
