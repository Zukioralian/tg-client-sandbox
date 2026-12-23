package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Arrays;

public final class ef extends mi2 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public ef(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = (short) i;
        this.e = bArr;
    }

    @Override // mi2, su3
    public final void b(fe3 fe3Var) {
        fe3Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ef.class != obj.getClass()) {
            return false;
        }
        ef efVar = (ef) obj;
        return this.d == efVar.d && this.b.equals(efVar.b) && Objects.equals(this.c, efVar.c) && Arrays.equals(this.e, efVar.e);
    }

    public final int hashCode() {
        int n = xu0.n((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((n + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
