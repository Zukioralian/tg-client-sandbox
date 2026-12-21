package org.telegram.ui.Opexgram;

public abstract class cz7 {
    public static int[] a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i <= 0 || i2 <= 0 || i >= 10000 || i2 >= 10000) {
            return null;
        }
        if (i > i3 || i2 > i4) {
            double d = i;
            double d2 = i2;
            double min = Math.min(i3 / d, i4 / d2);
            int round = (int) Math.round(d * min);
            i2 = (int) Math.round(d2 * min);
            i = round;
        }
        int i7 = i & (-2);
        int i8 = i2 & (-2);
        if (i7 < i5 || i8 < i6) {
            return null;
        }
        return new int[]{i7, i8};
    }
}
