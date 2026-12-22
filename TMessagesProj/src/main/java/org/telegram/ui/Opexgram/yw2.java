package org.telegram.ui.Opexgram;
import android.graphics.Rect;
import android.widget.PopupWindow;

public abstract class yw2 {
    public static void a(PopupWindow popupWindow, Rect rect) {
        popupWindow.setEpicenterBounds(rect);
    }

    public static void b(PopupWindow popupWindow, boolean z) {
        popupWindow.setIsClippedToScreen(z);
    }
}
