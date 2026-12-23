package org.telegram.ui.Opexgram;

public final class dy1 extends eh {
    public static final dy1 e;

    public dy1(int[] lengths) {
        super(lengths);
    }

    static {
        int[] iArr = new int[288];
        int i = 0;
        while (i < 144) {
            iArr[i] = 8;
            i++;
        }
        while (i < 256) {
            iArr[i] = 9;
            i++;
        }
        while (i < 280) {
            iArr[i] = 7;
            i++;
        }
        while (i < 288) {
            iArr[i] = 8;
            i++;
        }
        e = new dy1(iArr);
    }
}
