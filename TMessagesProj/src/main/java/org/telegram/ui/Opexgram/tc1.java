package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;


import androidx.recyclerview.widget.RecyclerView;
public final class tc1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ RecyclerView.ViewHolder b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ yc1 e;

    public tc1(yc1 yc1Var, RecyclerView.ViewHolder qVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = yc1Var;
        this.b = qVar;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = this.c;
                view.setAlpha(1.0f);
                if (this.e.animateByScale(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        Runnable runnable4;
        byte b = this.a;
        RecyclerView.ViewHolder qVar = this.b;
        yc1 yc1Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                View view = this.c;
                view.setAlpha(1.0f);
                if (yc1Var.animateByScale(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yc1Var.onRemoveAnimationUpdate(qVar);
                runnable = yc1Var.animationUpdatesListener;
                if (runnable != null) {
                    runnable2 = yc1Var.animationUpdatesListener;
                    runnable2.run();
                }
                yc1Var.dispatchRemoveFinished(qVar);
                yc1Var.mRemoveAnimations.remove(qVar);
                yc1Var.dispatchFinishedWhenDone();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                yc1Var.onAddAnimationUpdate(qVar);
                runnable3 = yc1Var.animationUpdatesListener;
                if (runnable3 != null) {
                    runnable4 = yc1Var.animationUpdatesListener;
                    runnable4.run();
                }
                yc1Var.dispatchAddFinished(qVar);
                yc1Var.mAddAnimations.remove(qVar);
                yc1Var.dispatchFinishedWhenDone();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        RecyclerView.ViewHolder qVar = this.b;
        yc1 yc1Var = this.e;
        switch (b) {
            case 0:
                yc1Var.dispatchRemoveStarting(qVar);
                break;
            default:
                yc1Var.dispatchAddStarting(qVar);
                break;
        }
    }

    public tc1(yc1 yc1Var, RecyclerView.ViewHolder qVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = yc1Var;
        this.b = qVar;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
