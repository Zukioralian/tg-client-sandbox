package org.telegram.ui.Opexgram;
import android.os.Build;
import android.widget.EdgeEffect;

public abstract class el8 {
    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return um1.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return um1.c(edgeEffect, f, f2);
        }
        tm1.a(edgeEffect, f, f2);
        return f;
    }
}
