package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.Map;

public final class ss1 {
    public static volatile ss1 a;
    public static final ss1 b;

    static {
        ss1 ss1Var = new ss1();
        Map map = Collections.EMPTY_MAP;
        b = ss1Var;
    }

    public static ss1 a() {
        ss1 ss1Var;
        u45 u45Var = u45.c;
        ss1 ss1Var2 = a;
        if (ss1Var2 != null) {
            return ss1Var2;
        }
        synchronized (ss1.class) {
            ss1Var = a;
            if (ss1Var == null) {
                Class cls = rs1.a;
                ss1 ss1Var3 = null;
                if (cls != null) {
                    try {
                        ss1Var3 = (ss1) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ss1Var = ss1Var3 != null ? ss1Var3 : b;
                a = ss1Var;
            }
        }
        return ss1Var;
    }
}
