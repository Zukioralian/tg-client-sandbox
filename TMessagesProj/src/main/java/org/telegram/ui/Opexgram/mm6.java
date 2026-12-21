package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class mm6 {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final bm6 b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = et6.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public mm6(bm6 bm6Var, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = bm6Var.a;
        this.a = i2;
        boolean z2 = false;
        wy8.g(i2 == iArr.length && i2 == zArr.length);
        this.b = bm6Var;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mm6.class != obj.getClass()) {
            return false;
        }
        mm6 mm6Var = (mm6) obj;
        return this.c == mm6Var.c && this.b.equals(mm6Var.b) && Arrays.equals(this.d, mm6Var.d) && Arrays.equals(this.e, mm6Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
