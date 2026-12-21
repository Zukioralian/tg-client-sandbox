package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class sc9 {
    public final String a;
    public final String b;
    public final boolean c;

    public sc9(String str, String str2, boolean z) {
        vy8.f(str);
        this.a = str;
        vy8.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc9)) {
            return false;
        }
        sc9 sc9Var = (sc9) obj;
        return rx8.a(this.a, sc9Var.a) && rx8.a(this.b, sc9Var.b) && rx8.a(null, null) && this.c == sc9Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        vy8.h(null);
        throw null;
    }
}
