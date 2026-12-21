package org.telegram.ui.Opexgram;
import android.view.WindowInsetsAnimation;

public final class o67 {
    public final ml2 a;
    public final ml2 b;

    public o67(WindowInsetsAnimation.Bounds bounds) {
        this.a = u67.f(bounds);
        this.b = u67.e(bounds);
    }

    public final String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }

    public o67(ml2 ml2Var, ml2 ml2Var2) {
        this.a = ml2Var;
        this.b = ml2Var2;
    }
}
