package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class a66 {
    public final String a;
    public final String b;
    public final b66 c;

    public a66(String str, String str2, b66 b66Var) {
        this.a = str;
        this.b = str2;
        this.c = b66Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a66)) {
            return false;
        }
        a66 a66Var = (a66) obj;
        return this.a.equals(a66Var.a) && this.b.equals(a66Var.b) && this.c.equals(a66Var.c);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}
