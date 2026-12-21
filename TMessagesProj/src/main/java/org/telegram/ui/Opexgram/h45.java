package org.telegram.ui.Opexgram;

public final class h45 {
    public final int a;
    public final boolean b;

    public h45(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h45.class != obj.getClass()) {
            return false;
        }
        h45 h45Var = (h45) obj;
        return this.a == h45Var.a && this.b == h45Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + (this.b ? 1 : 0);
    }
}
