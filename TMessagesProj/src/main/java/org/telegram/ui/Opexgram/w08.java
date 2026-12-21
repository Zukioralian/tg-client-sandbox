package org.telegram.ui.Opexgram;

public abstract class w08 {
    public static final t21 a(t21 t21Var, t21 t21Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) t21Var.fold(bool, new dw0((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) t21Var2.fold(bool, new dw0((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return t21Var.plus(t21Var2);
        }
        dw0 dw0Var = new dw0((byte) 3);
        zo1 zo1Var = zo1.a;
        t21 t21Var3 = (t21) t21Var.fold(zo1Var, dw0Var);
        Object obj = t21Var2;
        if (booleanValue2) {
            obj = t21Var2.fold(zo1Var, new dw0((byte) 4));
        }
        return t21Var3.plus((t21) obj);
    }

    public static final t21 b(b31 b31Var, t21 t21Var) {
        t21 a = a(b31Var.c(), t21Var, true);
        pd1 pd1Var = bk1.a;
        return (a == pd1Var || a.get(su0.b) != null) ? a : a.plus(pd1Var);
    }

    public static final er6 c(j21 j21Var, t21 t21Var, Object obj) {
        er6 er6Var = null;
        if ((j21Var instanceof d31) && t21Var.get(fr6.a) != null) {
            d31 d31Var = (d31) j21Var;
            while (true) {
                if ((d31Var instanceof zj1) || (d31Var = d31Var.getCallerFrame()) == null) {
                    break;
                }
                if (d31Var instanceof er6) {
                    er6Var = (er6) d31Var;
                    break;
                }
            }
            if (er6Var != null) {
                er6Var.T(t21Var, obj);
            }
        }
        return er6Var;
    }
}
