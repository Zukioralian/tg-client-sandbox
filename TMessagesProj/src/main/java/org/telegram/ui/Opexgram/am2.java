package org.telegram.ui.Opexgram;

public final class am2 extends mi2 {
    public final String b;
    public final String c;
    public final String d;

    public am2(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || am2.class != obj.getClass()) {
            return false;
        }
        am2 am2Var = (am2) obj;
        return this.c.equals(am2Var.c) && this.b.equals(am2Var.b) && this.d.equals(am2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + xu0.n(xu0.n(527, 31, this.b), 31, this.c);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
