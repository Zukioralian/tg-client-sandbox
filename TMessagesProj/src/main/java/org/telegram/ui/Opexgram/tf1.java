package org.telegram.ui.Opexgram;

public final class tf1 {
    public static final tf1 c = new tf1(new ke2((byte) 17));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = et6.a;
        d = "1";
        e = "2";
    }

    public tf1(ke2 ke2Var) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf1)) {
            return false;
        }
        tf1 tf1Var = (tf1) obj;
        return this.a == tf1Var.a && this.b == tf1Var.b;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
