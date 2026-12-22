package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

public final class vc1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc1 b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ yc1 e;

    public /* synthetic */ vc1(yc1 yc1Var, wc1 wc1Var, ViewPropertyAnimator viewPropertyAnimator, View view, byte b) {
        this.a = b;
        this.e = yc1Var;
        this.b = wc1Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        Runnable runnable4;
        byte b = this.a;
        yc1 yc1Var = this.e;
        View view = this.d;
        ViewPropertyAnimator viewPropertyAnimator = this.c;
        wc1 wc1Var = this.b;
        switch (b) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (yc1Var.animateByScale(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yc1Var.onChangeAnimationUpdate(wc1Var.a);
                runnable = yc1Var.animationUpdatesListener;
                if (runnable != null) {
                    runnable2 = yc1Var.animationUpdatesListener;
                    runnable2.run();
                }
                yc1Var.dispatchChangeFinished(wc1Var.a, true);
                yc1Var.mChangeAnimations.remove(wc1Var.a);
                yc1Var.dispatchFinishedWhenDone();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                if (yc1Var.animateByScale(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                yc1Var.onChangeAnimationUpdate(wc1Var.b);
                runnable3 = yc1Var.animationUpdatesListener;
                if (runnable3 != null) {
                    runnable4 = yc1Var.animationUpdatesListener;
                    runnable4.run();
                }
                yc1Var.dispatchChangeFinished(wc1Var.b, false);
                yc1Var.mChangeAnimations.remove(wc1Var.b);
                yc1Var.dispatchFinishedWhenDone();
                yc1Var.afterAnimateChangeImpl(wc1Var.a, wc1Var.b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        wc1 wc1Var = this.b;
        yc1 yc1Var = this.e;
        switch (b) {
            case 0:
                yc1Var.dispatchChangeStarting(wc1Var.a, true);
                break;
            default:
                yc1Var.dispatchChangeStarting(wc1Var.b, false);
                break;
        }
    }
}
