package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

public final class s67 extends v67 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final jt1 f = new jt1();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, w67 w67Var) {
        p67 i = i(view);
        if (i != null) {
            i.onEnd(w67Var);
            if (i.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), w67Var);
            }
        }
    }

    public static void f(View view, w67 w67Var, l77 l77Var, boolean z) {
        p67 i = i(view);
        if (i != null) {
            i.mDispachedInsets = l77Var;
            if (!z) {
                i.onPrepare(w67Var);
                z = i.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), w67Var, l77Var, z);
            }
        }
    }

    public static void g(View view, l77 l77Var, List list) {
        p67 i = i(view);
        if (i != null) {
            l77Var = i.onProgress(l77Var, list);
            if (i.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), l77Var, list);
            }
        }
    }

    public static void h(View view, w67 w67Var, o67 o67Var) {
        p67 i = i(view);
        if (i != null) {
            i.onStart(w67Var, o67Var);
            if (i.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), w67Var, o67Var);
            }
        }
    }

    public static p67 i(View view) {
        Object tag = view.getTag(2131296699);
        if (tag instanceof r67) {
            return ((r67) tag).a;
        }
        return null;
    }
    public s67(int i, long j, android.view.animation.Interpolator interpolator) {
        super(i, j, interpolator);
    }

}
