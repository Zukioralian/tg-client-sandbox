package org.telegram.ui.Opexgram;

public final class lp1 {
    public final String a;

    public lp1(String str) {
        if (str != null) {
            this.a = str;
        } else {
            f67.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp1)) {
            return false;
        }
        return this.a.equals(((lp1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return w80.m(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
