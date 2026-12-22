package org.telegram.ui.Opexgram;
import java.util.Map;
import java.util.Set;

public abstract class wg7 implements do7 {
    public transient ue7 a;
    public transient a2 b;

    public final Map a() {
        a2 a2Var = this.b;
        if (a2Var != null) {
            return a2Var;
        }
        yg7 yg7Var = (yg7) this;
        a2 a2Var2 = new a2(yg7Var, yg7Var.c, (byte) 2);
        this.b = a2Var2;
        return a2Var2;
    }

    public final Set b() {
        ue7 ue7Var = this.a;
        if (ue7Var != null) {
            return ue7Var;
        }
        yg7 yg7Var = (yg7) this;
        ue7 ue7Var2 = new ue7(yg7Var, yg7Var.c);
        this.a = ue7Var2;
        return ue7Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof do7) {
            return a().equals(((wg7) ((do7) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((jx0) ((a2) a()).d).hashCode();
    }

    public final String toString() {
        return ((jx0) ((a2) a()).d).toString();
    }
}
