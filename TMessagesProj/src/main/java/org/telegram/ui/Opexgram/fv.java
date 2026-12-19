package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class fv {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public fv(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fv)) {
            return false;
        }
        fv fvVar = (fv) obj;
        return this.c == fvVar.c && this.d == fvVar.d && Objects.equals(this.a, fvVar.a) && Objects.equals(this.b, fvVar.b);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }
}
