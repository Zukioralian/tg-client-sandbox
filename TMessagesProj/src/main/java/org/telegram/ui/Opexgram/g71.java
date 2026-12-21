package org.telegram.ui.Opexgram;

public final class g71 {
    public final p65 a;
    public final boolean b;

    public g71(p65 p65Var, boolean z) {
        this.a = p65Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g71) {
            g71 g71Var = (g71) obj;
            if (g71Var.a.equals(this.a) && g71Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
