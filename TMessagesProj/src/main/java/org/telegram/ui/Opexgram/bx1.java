package org.telegram.ui.Opexgram;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;

public abstract class bx1 {
    public static void a(Drawable drawable) {
        if (drawable instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) drawable).start();
        }
    }
}
