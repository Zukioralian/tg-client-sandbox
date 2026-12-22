package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.Map;

public final class lu8 {
    public static volatile lu8 a;
    public static volatile lu8 b;
    public static final lu8 c;

    static {
        lu8 lu8Var = new lu8();
        Map map = Collections.EMPTY_MAP;
        c = lu8Var;
    }

    public static void a() {
        if (a == null) {
            synchronized (lu8.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
