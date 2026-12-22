package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class xd0 implements vd0 {
    public final long a;
    public final long b;
    public final boolean c;
    public final cr2 d;

    public xd0(long j, long j2, boolean z, cr2 cr2Var) {
        wy8.g(j == -9223372036854775807L || j2 == -9223372036854775807L || j <= j2);
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = cr2Var;
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xd0.class != obj.getClass()) {
            return false;
        }
        xd0 xd0Var = (xd0) obj;
        return this.a == xd0Var.a && this.b == xd0Var.b && this.c == xd0Var.c && Objects.equals(this.d, xd0Var.d);
    }

    public final int hashCode() {
        int b = (((au8.b(this.b) + ((au8.b(this.a) + 527) * 31)) * 31) + (this.c ? 1 : 0)) * 31;
        cr2 cr2Var = this.d;
        return b + (cr2Var != null ? cr2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chapter: startTimeMs=");
        long j = this.a;
        sb.append(j == -9223372036854775807L ? "UNSET" : Long.valueOf(j));
        long j2 = this.b;
        String str = "";
        sb.append(j2 == -9223372036854775807L ? "" : x93.h(j2, ", endTimeMs="));
        sb.append(this.c ? ", hidden" : "");
        cr2 cr2Var = this.d;
        if (cr2Var != null) {
            str = ", title=" + cr2Var;
        }
        sb.append(str);
        return sb.toString();
    }
}
