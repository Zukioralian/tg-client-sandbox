package org.telegram.ui.Opexgram;

public final class km5 {
    public final nm5 a;
    public final nm5 b;

    public km5(nm5 nm5Var, nm5 nm5Var2) {
        this.a = nm5Var;
        this.b = nm5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || km5.class != obj.getClass()) {
            return false;
        }
        km5 km5Var = (km5) obj;
        return this.a.equals(km5Var.a) && this.b.equals(km5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        nm5 nm5Var = this.a;
        sb.append(nm5Var);
        nm5 nm5Var2 = this.b;
        if (nm5Var.equals(nm5Var2)) {
            str = "";
        } else {
            str = ", " + nm5Var2;
        }
        return w80.m(sb, str, "]");
    }
}
