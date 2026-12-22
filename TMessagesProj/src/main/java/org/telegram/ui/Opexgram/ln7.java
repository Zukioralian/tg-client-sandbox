package org.telegram.ui.Opexgram;

public final class ln7 extends dn7 {
    public final q55 a;

    public ln7(q55 q55Var) {
        this.a = q55Var;
    }

    @Override // dn7
    public final Object a() {
        return this.a;
    }

    @Override // dn7
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ln7) {
            return this.a.equals(((ln7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return x93.j("Optional.of(", this.a.toString(), ")");
    }
}
