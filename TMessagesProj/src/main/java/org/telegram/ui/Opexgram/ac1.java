package org.telegram.ui.Opexgram;

public abstract class ac1 {
    public static final xe1 a;

    static {
        String str;
        xe1 xe1Var;
        int i = fc6.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            pd1 pd1Var = bk1.a;
            td2 td2Var = k53.a;
            td2 td2Var2 = td2Var.e;
            xe1Var = td2Var;
            if (td2Var == null) {
                xe1Var = zb1.r;
            }
        } else {
            xe1Var = zb1.r;
        }
        a = xe1Var;
    }
}
