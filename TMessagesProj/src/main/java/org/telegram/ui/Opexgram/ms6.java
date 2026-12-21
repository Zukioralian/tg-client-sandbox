package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class ms6 extends mi2 {
    public final String b;
    public final String c;

    public ms6(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ms6.class != obj.getClass()) {
            return false;
        }
        ms6 ms6Var = (ms6) obj;
        return this.a.equals(ms6Var.a) && Objects.equals(this.b, ms6Var.b) && this.c.equals(ms6Var.c);
    }

    public final int hashCode() {
        int n = xu0.n(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((n + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
