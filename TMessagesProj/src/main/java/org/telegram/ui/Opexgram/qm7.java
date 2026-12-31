package org.telegram.ui.Opexgram;

public abstract class qm7 {
    public static final j01 a = new j01("NO_THREAD_ELEMENTS", (byte) 1);
    public static final dw0 b = new dw0((byte) 6);
    public static final dw0 c = new dw0((byte) 7);
    public static final dw0 d = new dw0((byte) 8);

    public static final void a(t21 t21Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof tf6)) {
                t21Var.fold(null, c).getClass();
                be4.c();
                return;
            }
            p21[] p21VarArr = ((tf6) obj).b;
            int length = p21VarArr.length - 1;
            if (length < 0) {
                return;
            }
            p21 p21Var = p21VarArr[length];
            throw null;
        }
    }

    public static final Object b(t21 t21Var) {
        Object fold = t21Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(t21 t21Var, Object obj) {
        if (obj == null) {
            obj = b(t21Var);
        }
        if (obj == Integer.valueOf(0)) {
            return a;
        }
        if (obj instanceof Integer) {
            return t21Var.fold(new tf6(((Number) obj).intValue(), t21Var), d);
        }
        be4.c();
        return null;
    }
}
