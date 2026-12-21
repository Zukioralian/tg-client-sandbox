package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class rv3 extends mi2 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public rv3(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rv3.class != obj.getClass()) {
            return false;
        }
        rv3 rv3Var = (rv3) obj;
        return this.b == rv3Var.b && this.c == rv3Var.c && this.d == rv3Var.d && Arrays.equals(this.e, rv3Var.e) && Arrays.equals(this.f, rv3Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
