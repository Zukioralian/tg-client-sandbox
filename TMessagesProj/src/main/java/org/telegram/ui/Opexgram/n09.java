package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class n09 {
    public final e09 a;
    public final Integer b;

    public /* synthetic */ n09(by5 by5Var) {
        this.a = (e09) by5Var.b;
        this.b = (Integer) by5Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n09)) {
            return false;
        }
        n09 n09Var = (n09) obj;
        return rx8.a(this.a, n09Var.a) && rx8.a(this.b, n09Var.b) && rx8.a(null, null) && rx8.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
