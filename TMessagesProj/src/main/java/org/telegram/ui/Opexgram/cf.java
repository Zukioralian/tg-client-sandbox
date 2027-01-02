package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class cf {
    public final int a;
    public final ve b;
    public final Object c;
    public final String d;

    public cf(ve veVar, Object teVar, String str) {
        this.b = veVar;
        this.c = teVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{veVar, teVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) obj;
        return rx8.a(this.b, cfVar.b) && rx8.a(this.c, cfVar.c) && rx8.a(this.d, cfVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
