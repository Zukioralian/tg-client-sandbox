package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class zi2 {
    public static final zi2 b;
    public final float a;

    static {
        yi2 yi2Var = new yi2();
        yi2Var.a = 0.5f;
        b = new zi2(yi2Var);
    }

    public zi2(yi2 yi2Var) {
        this.a = yi2Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zi2) {
            return zi2.class.equals(zi2.class) && Float.compare(this.a, ((zi2) obj).a) == 0 && rx8.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zi2.class, Float.valueOf(this.a), null});
    }
}
