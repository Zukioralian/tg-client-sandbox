package org.telegram.ui.Opexgram;
import android.transition.Transition;
import android.widget.PopupWindow;

public abstract class nm3 {
    public static void a(PopupWindow popupWindow, Transition transition) {
        popupWindow.setEnterTransition(transition);
    }

    public static void b(PopupWindow popupWindow, Transition transition) {
        popupWindow.setExitTransition(transition);
    }
}
