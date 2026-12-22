package org.telegram.ui.Opexgram;
import java.util.Map;
import java.util.Set;

public abstract class or9 implements sm7 {
    public transient p99 a;
    public transient a2 b;

    public final Map a() {
        a2 a2Var = this.b;
        if (a2Var != null) {
            return a2Var;
        }
        vr9 vr9Var = (vr9) this;
        a2 a2Var2 = new a2(vr9Var, vr9Var.c, (byte) 1);
        this.b = a2Var2;
        return a2Var2;
    }

    public final Set b() {
        p99 p99Var = this.a;
        if (p99Var != null) {
            return p99Var;
        }
        vr9 vr9Var = (vr9) this;
        p99 p99Var2 = new p99(vr9Var, vr9Var.c);
        this.a = p99Var2;
        return p99Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sm7) {
            return a().equals(((or9) ((sm7) obj)).a());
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
