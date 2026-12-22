package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

public final class q67 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ w67 a;
    public final /* synthetic */ l77 b;
    public final /* synthetic */ l77 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public q67(w67 w67Var, l77 l77Var, l77 l77Var2, int i, View view) {
        this.a = w67Var;
        this.b = l77Var;
        this.c = l77Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        w67 w67Var = this.a;
        v67 v67Var = w67Var.a;
        v67Var.d(animatedFraction);
        float b = v67Var.b();
        PathInterpolator pathInterpolator = s67.e;
        int i = Build.VERSION.SDK_INT;
        l77 l77Var = this.b;
        b77 a77Var = i >= 34 ? new a77(l77Var) : i >= 30 ? new z67(l77Var) : i >= 29 ? new y67(l77Var) : new x67(l77Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            i77 i77Var = l77Var.a;
            if (i3 == 0) {
                a77Var.c(i2, i77Var.f(i2));
            } else {
                ml2 f = i77Var.f(i2);
                ml2 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                a77Var.c(i2, l77.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        s67.g(this.e, a77Var.b(), Collections.singletonList(w67Var));
    }
}
