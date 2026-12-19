package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class wk5 {
    public static final wk5 b;
    public final ek2 a;

    static {
        k95 k95Var = new k95((byte) 1, false);
        k95Var.b = ek2.p(2, 1, 5);
        b = new wk5(k95Var);
    }

    public wk5(k95 k95Var) {
        this.a = (ek2) k95Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wk5) && this.a.equals(((wk5) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(new Object[]{this.a, null, null, bool, bool, bool, bool, bool});
    }
}
