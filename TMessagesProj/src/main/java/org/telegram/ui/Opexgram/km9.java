package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class km9 {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ km9(wv0 wv0Var) {
        this.a = (Boolean) wv0Var.a;
        this.b = (Boolean) wv0Var.b;
        this.c = (Boolean) wv0Var.c;
        this.d = (Boolean) wv0Var.d;
        this.e = (Boolean) wv0Var.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof km9)) {
            return false;
        }
        km9 km9Var = (km9) obj;
        return rx8.a(this.a, km9Var.a) && rx8.a(this.b, km9Var.b) && rx8.a(this.c, km9Var.c) && rx8.a(this.d, km9Var.d) && rx8.a(this.e, km9Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
