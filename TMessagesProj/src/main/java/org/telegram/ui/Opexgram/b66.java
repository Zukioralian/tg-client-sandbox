package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.HashMap;

public final class b66 {
    public final String a;
    public final wj2 b;
    public final wj2 c;
    public final wj2 d;

    public b66(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = wj2.a(hashMap);
        this.c = wj2.a(hashMap2);
        this.d = wj2.a(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b66)) {
            return false;
        }
        b66 b66Var = (b66) obj;
        return Objects.equals(this.a, b66Var.a) && this.b.equals(b66Var.b) && this.c.equals(b66Var.c) && this.d.equals(b66Var.d);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c, this.d});
    }
}
