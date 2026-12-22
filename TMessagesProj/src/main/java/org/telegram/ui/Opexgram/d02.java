package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.List;

public final class d02 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d02)) {
            return false;
        }
        d02 d02Var = (d02) obj;
        return Objects.equals(this.a, d02Var.a) && Objects.equals(this.b, d02Var.b) && Objects.equals(this.c, d02Var.c);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }
}
