package org.telegram.ui.Opexgram;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public abstract class px6 {
    public static final Method a;
    public static final boolean b;

    static {
        b = Build.VERSION.SDK_INT >= 27;
        Method declaredMethod;
        try {
            declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
            declaredMethod = null;
        }
        a = declaredMethod;
        if (declaredMethod != null && !declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
    }

    public static boolean a(View view) {
        WeakHashMap weakHashMap = mw6.a;
        return view.getLayoutDirection() == 1;
    }
}
