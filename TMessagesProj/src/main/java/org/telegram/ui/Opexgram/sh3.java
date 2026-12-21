package org.telegram.ui.Opexgram;
import java.util.List;

public final class sh3 {
    public final sj2 a;
    public final int b;
    public final long c;

    public sh3(long j, int i, List list) {
        this.a = sj2.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh3)) {
            return false;
        }
        sh3 sh3Var = (sh3) obj;
        return this.a.equals(sh3Var.a) && this.b == sh3Var.b && this.c == sh3Var.c;
    }

    public final int hashCode() {
        return au8.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
