package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class wy7 {
    public final r29 a;
    public final Boolean b;
    public final d79 c;

    public /* synthetic */ wy7(pw3 pw3Var) {
        this.a = (r29) pw3Var.b;
        this.b = (Boolean) pw3Var.c;
        this.c = (d79) pw3Var.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wy7)) {
            return false;
        }
        wy7 wy7Var = (wy7) obj;
        return rx8.a(this.a, wy7Var.a) && rx8.a(this.b, wy7Var.b) && rx8.a(null, null) && rx8.a(this.c, wy7Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
