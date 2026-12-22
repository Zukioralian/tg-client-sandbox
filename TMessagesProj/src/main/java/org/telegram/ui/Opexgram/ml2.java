package org.telegram.ui.Opexgram;
import android.graphics.Insets;

public final class ml2 {
    public static final ml2 e = new ml2(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ml2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static ml2 a(ml2 ml2Var, ml2 ml2Var2) {
        return b(Math.max(ml2Var.a, ml2Var2.a), Math.max(ml2Var.b, ml2Var2.b), Math.max(ml2Var.c, ml2Var2.c), Math.max(ml2Var.d, ml2Var2.d));
    }

    public static ml2 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new ml2(i, i2, i3, i4);
    }

    public static ml2 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return fi.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ml2.class != obj.getClass()) {
            return false;
        }
        ml2 ml2Var = (ml2) obj;
        return this.d == ml2Var.d && this.a == ml2Var.a && this.c == ml2Var.c && this.b == ml2Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
