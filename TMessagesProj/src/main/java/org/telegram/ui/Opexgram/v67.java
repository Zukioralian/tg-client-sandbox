package org.telegram.ui.Opexgram;
import android.view.animation.Interpolator;

public abstract class v67 {
    public final int a;
    public float b;
    public final Interpolator c;
    public final short d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public v67(int i, long j, Interpolator interpolator) {
        this.a = i;
        this.c = interpolator;
        this.d = (short) ((int) j);
    }

    public long a() {
        return this.d;
    }

    public float b() {
        float f = this.b;
        Interpolator interpolator = this.c;
        return interpolator != null ? interpolator.getInterpolation(f) : f;
    }

    public int c() {
        return this.a;
    }

    public void d(float f) {
        this.b = f;
    }
}
