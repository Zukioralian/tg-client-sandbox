package org.telegram.ui.Opexgram;

import android.os.Build;
import android.view.View;
import android.view.Window;

public abstract class t39 {
    public static void a(Window window) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            vu5.t(window);
        } else if (i >= 30) {
            vu5.s(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }
}
