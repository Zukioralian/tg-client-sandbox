package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class cr2 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = et6.a;
        c = "0";
        d = "1";
    }

    public cr2(String str, String str2) {
        this.a = et6.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cr2.class == obj.getClass()) {
            cr2 cr2Var = (cr2) obj;
            if (Objects.equals(this.a, cr2Var.a) && Objects.equals(this.b, cr2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        String str = this.a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return w80.m(sb, this.b, "' }");
    }
}
