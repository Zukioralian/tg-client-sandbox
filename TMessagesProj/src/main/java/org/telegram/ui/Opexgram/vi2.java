package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class vi2 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public vi2(float f, int i, String str, String str2) {
        int i2 = xl8.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vi2)) {
            return false;
        }
        vi2 vi2Var = (vi2) obj;
        return rx8.a(this.a, vi2Var.a) && Float.compare(this.b, vi2Var.b) == 0 && this.c == vi2Var.c && rx8.a(this.d, vi2Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        pw3 pw3Var = new pw3(vi2.class.getSimpleName(), (byte) 23);
        byte b = 20;
        pw3 pw3Var2 = new pw3(b);
        ((pw3) pw3Var.d).d = pw3Var2;
        pw3Var.d = pw3Var2;
        pw3Var2.c = this.a;
        pw3Var2.b = "text";
        String valueOf = String.valueOf(this.b);
        tk7 tk7Var = new tk7(b);
        ((pw3) pw3Var.d).d = tk7Var;
        pw3Var.d = tk7Var;
        tk7Var.c = valueOf;
        tk7Var.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        tk7 tk7Var2 = new tk7(b);
        ((pw3) pw3Var.d).d = tk7Var2;
        tk7Var2.c = valueOf2;
        tk7Var2.b = "index";
        pw3 pw3Var3 = new pw3(b);
        tk7Var2.d = pw3Var3;
        pw3Var.d = pw3Var3;
        pw3Var3.c = this.d;
        pw3Var3.b = "mid";
        return pw3Var.toString();
    }
}
