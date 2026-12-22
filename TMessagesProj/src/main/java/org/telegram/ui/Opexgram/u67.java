package org.telegram.ui.Opexgram;
import android.view.ViewGroup;
import android.view.WindowInsetsAnimation;
import org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider;

public final class u67 extends v67 {
    public final WindowInsetsAnimation e;

    public u67(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, 0L, null);
        this.e = windowInsetsAnimation;
    }

    public static ml2 e(WindowInsetsAnimation.Bounds bounds) {
        return ml2.c(bounds.getUpperBound());
    }

    public static ml2 f(WindowInsetsAnimation.Bounds bounds) {
        return ml2.c(bounds.getLowerBound());
    }

    public static void g(ViewGroup viewGroup, WindowAnimatedInsetsProvider windowAnimatedInsetsProvider) {
        viewGroup.setWindowInsetsAnimationCallback(new t67(windowAnimatedInsetsProvider));
    }

    @Override // v67
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // v67
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // v67
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // v67
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
