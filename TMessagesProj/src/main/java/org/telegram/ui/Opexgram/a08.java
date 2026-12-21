package org.telegram.ui.Opexgram;

public abstract class a08 {
    public static int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 90) {
            return 1;
        }
        if (i == 180) {
            return 2;
        }
        if (i == 270) {
            return 3;
        }
        bq2.j(rq5.o(i, "Invalid rotation: "));
        return 0;
    }
}
