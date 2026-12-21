package org.telegram.ui.Opexgram;
import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;

public abstract class hy8 {
    public static yk4 a(Object obj, ActionBarPopupWindow actionBarPopupWindow) {
        if (obj != null && Build.VERSION.SDK_INT >= 34 && (obj instanceof yk4)) {
            ((yk4) obj).b();
        }
        if (!bl4.c() || actionBarPopupWindow.getContentView() == null) {
            return null;
        }
        return l3.a(actionBarPopupWindow);
    }
}
