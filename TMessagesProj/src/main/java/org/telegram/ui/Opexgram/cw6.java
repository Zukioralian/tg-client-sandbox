package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.WindowInsets;

public abstract class cw6 {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = ow6.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
