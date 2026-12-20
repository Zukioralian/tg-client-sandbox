package org.telegram.ui.Opexgram;
import android.view.Choreographer;

public abstract class k35 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new m32(runnable, (byte) 3));
    }
}
