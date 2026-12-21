package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class r05 extends mi2 {
    public final String b;
    public final byte[] c;

    public r05(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r05.class != obj.getClass()) {
            return false;
        }
        r05 r05Var = (r05) obj;
        return this.b.equals(r05Var.b) && Arrays.equals(this.c, r05Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + xu0.n(527, 31, this.b);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
