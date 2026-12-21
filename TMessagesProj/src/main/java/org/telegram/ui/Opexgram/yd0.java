package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class yd0 extends mi2 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final mi2[] f;

    public yd0(String str, boolean z, boolean z2, String[] strArr, mi2[] mi2VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = mi2VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yd0.class != obj.getClass()) {
            return false;
        }
        yd0 yd0Var = (yd0) obj;
        return this.c == yd0Var.c && this.d == yd0Var.d && this.b.equals(yd0Var.b) && Arrays.equals(this.e, yd0Var.e) && Arrays.equals(this.f, yd0Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
