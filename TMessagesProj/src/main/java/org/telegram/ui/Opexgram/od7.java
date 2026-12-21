package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class od7 implements te {
    public static final od7 c;
    public final boolean a;
    public final String b;

    static {
        by5 by5Var = new by5((byte) 12, false);
        by5Var.b = Boolean.FALSE;
        c = new od7(by5Var);
    }

    public od7(by5 by5Var) {
        this.a = ((Boolean) by5Var.b).booleanValue();
        this.b = (String) by5Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof od7)) {
            return false;
        }
        od7 od7Var = (od7) obj;
        return rx8.a(null, null) && this.a == od7Var.a && rx8.a(this.b, od7Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
