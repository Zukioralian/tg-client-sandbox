package org.telegram.ui.Opexgram;

public abstract class zj7 {
    public static final j01 a = new j01("COMPLETING_ALREADY", (byte) 1);
    public static final j01 b = new j01("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final j01 c = new j01("COMPLETING_RETRY", (byte) 1);
    public static final j01 d = new j01("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final j01 e = new j01("SEALED", (byte) 1);
    public static final xo1 f = new xo1(false);
    public static final xo1 g = new xo1(true);

    public static final Object a(Object obj) {
        ik2 ik2Var = obj instanceof ik2 ? (ik2) obj : null;
        return ik2Var != null ? ik2Var.a : obj;
    }
}
