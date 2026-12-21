package org.telegram.ui.Opexgram;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

public abstract class ew6 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131296699);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static l77 b(View view, l77 l77Var, Rect rect) {
        WindowInsets g = l77Var.g();
        if (g != null) {
            return l77.h(view, view.computeSystemWindowInsets(g, rect));
        }
        rect.setEmpty();
        return l77Var;
    }

    public static ColorStateList c(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode d(View view) {
        return view.getBackgroundTintMode();
    }

    public static float e(View view) {
        return view.getElevation();
    }

    public static String f(View view) {
        return view.getTransitionName();
    }

    public static void g(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void h(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void i(View view, float f) {
        view.setElevation(f);
    }

    public static void j(View view, b54 b54Var) {
        dw6 dw6Var = b54Var != null ? new dw6(view, b54Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(2131296688, dw6Var);
        }
        if (view.getTag(2131296687) != null) {
            return;
        }
        if (dw6Var != null) {
            view.setOnApplyWindowInsetsListener(dw6Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131296699));
        }
    }

    public static void k(View view, String str) {
        view.setTransitionName(str);
    }

    public static void l(View view) {
        view.stopNestedScroll();
    }
}
