package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class b28 {
    public final if9 a;
    public final Boolean b;
    public final km9 c;

    public /* synthetic */ b28(pw3 pw3Var) {
        this.a = (if9) pw3Var.b;
        this.b = (Boolean) pw3Var.c;
        this.c = (km9) pw3Var.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b28)) {
            return false;
        }
        b28 b28Var = (b28) obj;
        return rx8.a(this.a, b28Var.a) && rx8.a(this.b, b28Var.b) && rx8.a(null, null) && rx8.a(this.c, b28Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
