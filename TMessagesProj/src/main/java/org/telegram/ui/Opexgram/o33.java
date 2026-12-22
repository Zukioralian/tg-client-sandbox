package org.telegram.ui.Opexgram;
import android.view.animation.Interpolator;

public abstract class o33 implements Interpolator {
    public final float[] a;
    public final float b;

    public o33(float[] fArr) {
        this.a = fArr;
        this.b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.b;
        float e = yz4.e(min, f2, f, f2);
        float f3 = fArr[min];
        return nv1.y(fArr[min + 1], f3, e, f3);
    }
}
