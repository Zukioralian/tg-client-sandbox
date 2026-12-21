package org.telegram.ui.Opexgram;

public final class hs1 {
    public final bm6 a;
    public final int[] b;

    public hs1(bm6 bm6Var, int... iArr) {
        if (iArr.length == 0) {
            ak7.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = bm6Var;
        this.b = iArr;
    }
}
