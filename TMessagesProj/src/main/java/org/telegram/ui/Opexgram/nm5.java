package org.telegram.ui.Opexgram;

public final class nm5 {
    public static final nm5 c = new nm5(0, 0);
    public final long a;
    public final long b;

    public nm5(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nm5.class == obj.getClass()) {
            nm5 nm5Var = (nm5) obj;
            if (this.a == nm5Var.a && this.b == nm5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.a);
        sb.append(", position=");
        return x93.i(this.b, "]", sb);
    }
}
