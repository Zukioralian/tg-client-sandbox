package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.animation.Animator;
import android.animation.ValueAnimator;

public abstract class kn2 implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final RecyclerView.ViewHolder e;
    public final int f;
    public final ValueAnimator h;
    public boolean l;
    public float n;
    public float p;
    public boolean r = false;
    public boolean s = false;
    public float t;

    public kn2(RecyclerView.ViewHolder qVar, int i, float f, float f2, float f3, float f4) {
        this.f = i;
        this.e = qVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new jn2(this));
        ofFloat.setTarget(qVar.itemView);
        ofFloat.addListener(this);
        this.t = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.t = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.s) {
            this.e.setIsRecyclable(true);
        }
        this.s = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
