package org.telegram.ui.Opexgram;

import android.content.Context;

/** Particle state for the Opexgram settings header nut animation. */
public final class ek4 {
    public static final float[] u = {3.1f, 3.5f};

    public final Context a;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public float l;
    public volatile int m;
    public int o;
    public final float[] b = new float[6];
    public final float[] c = new float[6];
    public final float[] d = new float[6];
    public final float[] e = {-1.0f, -1.0f};
    public final float[] f = new float[2];
    public int k = -1;
    public int n = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;

    public ek4(Context context) {
        this.a = context.getApplicationContext();
    }

    public final float a(int i) {
        float f = this.e[i];
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f < 0.35f) {
            return 1.0f;
        }
        float f2 = 1.0f - ((f - 0.35f) / 2.4f);
        return f2 * f2;
    }
}
