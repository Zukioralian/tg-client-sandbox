package org.telegram.ui.Opexgram;

public abstract class zt7 {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            bq2.i(i3, xu0.s("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            bq2.j(yz4.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
