package org.telegram.ui.Opexgram;

public final class im6 {
    public static final im6 d = new im6(new uk2());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = et6.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public im6(uk2 uk2Var) {
        this.a = uk2Var.a;
        this.b = uk2Var.b;
        this.c = uk2Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && im6.class == obj.getClass()) {
            im6 im6Var = (im6) obj;
            if (this.a == im6Var.a && this.b == im6Var.b && this.c == im6Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
