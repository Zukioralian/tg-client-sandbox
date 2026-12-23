package org.telegram.ui.Opexgram;

public final class nf1 {
    public final p65 a;
    public final byte b;
    public final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public nf1(p65 p65Var, int i, int i2) {
        this.a = p65Var;
        this.b = (byte) i;
        this.c = i2 != 0;
    }

    public static nf1 a(Class cls) {
        return new nf1(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nf1)) {
            return false;
        }
        nf1 nf1Var = (nf1) obj;
        return this.a.equals(nf1Var.a) && this.b == nf1Var.b && this.c == nf1Var.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ (this.c ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        sb.append(b == 1 ? "required" : b == 0 ? "optional" : "set");
        sb.append(", injection=");
        boolean z = this.c;
        str = z ? "provider" : "direct";
        return w80.m(sb, str, "}");
    }

    public nf1(int i, int i2, Class cls) {
        this(p65.a(cls), i, i2);
    }
}
