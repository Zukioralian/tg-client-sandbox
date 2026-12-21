package org.telegram.ui.Opexgram;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProvider;

public abstract class fn8 {
    public static void a(ActionBar actionBar, BlurredBackgroundProvider blurredBackgroundProvider) {
        ef4.a();
        if (!ef4.c || actionBar == null || blurredBackgroundProvider == null) {
            return;
        }
        actionBar.setGlassExpressive(blurredBackgroundProvider);
    }
}
