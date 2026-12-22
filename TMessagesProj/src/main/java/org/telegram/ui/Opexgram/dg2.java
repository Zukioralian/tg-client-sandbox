package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class dg2 {
    public final t02 a;
    public final String b;
    public final String c;

    public dg2(t02 t02Var, String str, String str2) {
        s02 a = t02Var.a();
        a.a = null;
        a.l = null;
        this.a = new t02(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg2)) {
            return false;
        }
        dg2 dg2Var = (dg2) obj;
        return this.a.equals(dg2Var.a) && Objects.equals(this.b, dg2Var.b) && Objects.equals(this.c, dg2Var.c);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}
