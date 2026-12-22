package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

public final class dw6 implements View.OnApplyWindowInsetsListener {
    public l77 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ b54 c;

    public dw6(View view, b54 b54Var) {
        this.b = view;
        this.c = b54Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        l77 h = l77.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        b54 b54Var = this.c;
        if (i < 30) {
            ew6.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return b54Var.onApplyWindowInsets(view, h).g();
            }
        }
        this.a = h;
        l77 onApplyWindowInsets = b54Var.onApplyWindowInsets(view, h);
        if (i >= 30) {
            return onApplyWindowInsets.g();
        }
        WeakHashMap weakHashMap = mw6.a;
        cw6.c(view);
        return onApplyWindowInsets.g();
    }
}
