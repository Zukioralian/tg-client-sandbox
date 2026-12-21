package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.WindowInsets;

public abstract class fw6 {
    public static l77 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        l77 h = l77.h(null, rootWindowInsets);
        i77 i77Var = h.a;
        i77Var.r(h);
        i77Var.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
