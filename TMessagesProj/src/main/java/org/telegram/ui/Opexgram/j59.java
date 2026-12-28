package org.telegram.ui.Opexgram;

public abstract class j59 {
    public static void a(int count, Object[] values) {
        for (int i = 0; i < count; i++) {
            if (values[i] == null) {
                f67.j(rq5.o(i, "at index "));
                return;
            }
        }
    }
}
