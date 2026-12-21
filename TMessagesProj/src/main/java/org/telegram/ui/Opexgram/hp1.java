package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class hp1 {
    public final lp1 a;
    public final byte[] b;

    public hp1(lp1 lp1Var, byte[] bArr) {
        if (lp1Var == null) {
            f67.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            f67.j("bytes is null");
            throw null;
        }
        this.a = lp1Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp1)) {
            return false;
        }
        hp1 hp1Var = (hp1) obj;
        if (this.a.equals(hp1Var.a)) {
            return Arrays.equals(this.b, hp1Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
