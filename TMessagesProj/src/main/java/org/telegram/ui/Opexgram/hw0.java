package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class hw0 extends mi2 {
    public final String b;
    public final String c;
    public final String d;

    public hw0(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hw0.class != obj.getClass()) {
            return false;
        }
        hw0 hw0Var = (hw0) obj;
        return this.c.equals(hw0Var.c) && this.b.equals(hw0Var.b) && Objects.equals(this.d, hw0Var.d);
    }

    public final int hashCode() {
        int n = xu0.n(xu0.n(527, 31, this.b), 31, this.c);
        String str = this.d;
        return n + (str != null ? str.hashCode() : 0);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
