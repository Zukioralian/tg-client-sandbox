package org.telegram.ui.Opexgram;

public enum xp1 {
    L(1),
    M(0),
    Q(3),
    H(2);

    public static final xp1[] e;
    public final byte a;

    static {
        e = new xp1[]{M, L, H, Q};
    }

    xp1(int i) {
        this.a = (byte) i;
    }
}
