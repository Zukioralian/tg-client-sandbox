package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class g52 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public g52(i52 i52Var, h52 h52Var) {
        this.a = (byte) 0;
        this.c = i52Var;
        this.b = h52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                ((nx6) this.b).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                i52 i52Var = (i52) obj;
                i52Var.c.remove((h52) obj2);
                i52Var.a();
                break;
            case 1:
                ((nx6) obj2).onAnimationEnd();
                break;
            default:
                w67 w67Var = (w67) obj2;
                w67Var.a.d(1.0f);
                s67.e((View) obj, w67Var);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ((nx6) this.b).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ g52(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
