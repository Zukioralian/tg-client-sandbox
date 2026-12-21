package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.animation.Interpolator;

public final class w67 {
    public v67 a;

    public w67(int i, long j, Interpolator interpolator) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new u67(yd1.b(i, j, interpolator));
        } else {
            this.a = new s67(i, j, interpolator);
        }
    }
}
