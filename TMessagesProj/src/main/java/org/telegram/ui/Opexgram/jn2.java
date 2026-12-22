package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;

public final class jn2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ kn2 a;

    public jn2(kn2 kn2Var) {
        this.a = kn2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.t = valueAnimator.getAnimatedFraction();
    }
}
