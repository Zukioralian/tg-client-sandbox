package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class ld9 {
    public final id9 a;
    public final Integer b;

    public /* synthetic */ ld9(by5 by5Var) {
        this.a = (id9) by5Var.b;
        this.b = (Integer) by5Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ld9)) {
            return false;
        }
        ld9 ld9Var = (ld9) obj;
        return rx8.a(this.a, ld9Var.a) && rx8.a(this.b, ld9Var.b) && rx8.a(null, null) && rx8.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
