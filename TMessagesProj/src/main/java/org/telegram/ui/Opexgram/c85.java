package org.telegram.ui.Opexgram;

public final class c85 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public c85(String str, long j, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final c85 a(c85 c85Var, String str) {
        c85 c85Var2;
        String c = k39.c(str, this.c);
        if (c85Var == null) {
            return null;
        }
        long j = c85Var.b;
        if (!c.equals(k39.c(str, c85Var.c))) {
            return null;
        }
        long j2 = this.b;
        if (j2 != -1) {
            long j3 = this.a;
            c85Var2 = null;
            if (j3 + j2 == c85Var.a) {
                return new c85(c, j3, j != -1 ? j2 + j : -1L);
            }
        } else {
            c85Var2 = null;
        }
        if (j != -1) {
            long j4 = c85Var.a;
            if (j4 + j == this.a) {
                return new c85(c, j4, j2 != -1 ? j + j2 : -1L);
            }
        }
        return c85Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c85.class == obj.getClass()) {
            c85 c85Var = (c85) obj;
            if (this.a == c85Var.a && this.b == c85Var.b && this.c.equals(c85Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int hashCode = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        this.d = hashCode;
        return hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return x93.i(this.b, ")", sb);
    }
}
