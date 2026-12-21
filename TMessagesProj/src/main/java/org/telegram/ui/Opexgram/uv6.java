package org.telegram.ui.Opexgram;

public final class uv6 {
    public static final uv6 d = new uv6(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = et6.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public uv6(int i, int i2, float f2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uv6) {
            uv6 uv6Var = (uv6) obj;
            if (this.a == uv6Var.a && this.b == uv6Var.b && this.c == uv6Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public uv6(int i, int i2) {
        this(i, i2, 1.0f);
    }
}
