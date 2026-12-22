package org.telegram.ui.Opexgram;
import android.view.animation.Interpolator;

public final class gn2 implements Interpolator {
    public final /* synthetic */ byte a;

    public gn2(byte a) {
        this.a = a;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        switch (this.a) {
            case 0:
                return f * f * f * f * f;
            case 1:
            case 2:
            default:
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }
}
