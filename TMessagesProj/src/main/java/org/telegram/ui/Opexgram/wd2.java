package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;

public enum wd2 {
    n(R.string.OpexgramHapticEffectNone, new int[0], new float[0], new int[0], -1, new long[0], new int[0], -1),
    p(R.string.OpexgramHapticEffectSelection, new int[]{7}, new float[]{0.3f}, new int[]{0}, 2, new long[]{2}, new int[]{60}, 9),
    r(R.string.OpexgramHapticEffectTick, new int[]{7}, new float[]{0.55f}, new int[]{0}, 2, new long[]{7}, new int[]{95}, 3),
    s(R.string.OpexgramHapticEffectSoft, new int[]{8}, new float[]{0.65f}, new int[]{0}, 2, new long[]{12}, new int[]{110}, 3),
    t(R.string.OpexgramHapticEffectClick, new int[]{1}, new float[]{0.6f}, new int[]{0}, 0, new long[]{7}, new int[]{150}, 3),
    v(R.string.OpexgramHapticEffectRigid, new int[]{1}, new float[]{0.95f}, new int[]{0}, 0, new long[]{3}, new int[]{225}, 3),
    w(R.string.OpexgramHapticEffectHeavy, new int[]{2}, new float[]{1.0f}, new int[]{0}, 5, new long[]{9}, new int[]{255}, 0),
    x(R.string.OpexgramHapticEffectDouble, new int[]{1, 1}, new float[]{0.6f, 0.6f}, new int[]{0, 70}, 1, new long[]{7, 60, 7}, new int[]{150, 0, 150}, 3),
    y(R.string.OpexgramHapticEffectRise, new int[]{4}, new float[]{0.6f}, new int[]{0}, 0, new long[]{10, 10, 10, 12}, new int[]{60, 110, 175, 235}, 3),
    z(R.string.OpexgramHapticEffectFall, new int[]{6}, new float[]{0.6f}, new int[]{0}, 2, new long[]{12, 10, 10, 10}, new int[]{235, 175, 110, 60}, 3),
    E(R.string.OpexgramHapticEffectSuccess, new int[]{4, 1}, new float[]{0.4f, 0.75f}, new int[]{0, 0}, 0, new long[]{14, 65, 14}, new int[]{175, 0, 255}, 3),
    F(R.string.OpexgramHapticEffectWarning, new int[]{1, 7}, new float[]{0.8f, 0.5f}, new int[]{0, 80}, 1, new long[]{14, 64, 14}, new int[]{225, 0, 175}, 0),
    G(R.string.OpexgramHapticEffectError, new int[]{1, 1, 1}, new float[]{0.75f, 0.75f, 1.0f}, new int[]{0, 60, 60}, 1, new long[]{14, 48, 14, 48, 20}, new int[]{200, 0, 200, 0, 255}, 0);

    public final int a;
    public final int[] b;
    public final float[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] h;
    public final int l;

    wd2(int i, int[] iArr, float[] fArr, int[] iArr2, int i2, long[] jArr, int[] iArr3, int i3) {
        this.a = i;
        this.b = iArr;
        this.c = fArr;
        this.d = iArr2;
        this.e = i2;
        this.f = jArr;
        this.h = iArr3;
        this.l = i3;
    }

    public final boolean a() {
        return this == n;
    }
}
