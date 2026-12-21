package org.telegram.ui.Opexgram;

public final class wx4 {
    public final ny1 a;

    public wx4(ny1 ny1Var) {
        this.a = ny1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wx4) {
            return this.a.equals(((wx4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
