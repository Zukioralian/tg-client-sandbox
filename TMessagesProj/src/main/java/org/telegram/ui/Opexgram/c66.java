package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Objects;

public final class c66 {
    public final int a;
    public final long b;
    public final Uri c;
    public final sj2 d;
    public final sj2 e;

    public c66(int i, long j, Uri uri, gb5 gb5Var, gb5 gb5Var2) {
        this.a = i;
        this.b = j;
        this.c = uri;
        this.d = sj2.q(gb5Var);
        this.e = sj2.q(gb5Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c66)) {
            return false;
        }
        c66 c66Var = (c66) obj;
        return this.a == c66Var.a && this.b == c66Var.b && Objects.equals(this.c, c66Var.c) && Objects.equals(this.d, c66Var.d) && Objects.equals(this.e, c66Var.e);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e});
    }
}
