package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class wc {
    public final long a;
    public final kg6 b;
    public final int c;
    public final uk3 d;
    public final long e;
    public final kg6 f;
    public final int g;
    public final uk3 h;
    public final long i;
    public final long j;

    public wc(long j, kg6 kg6Var, int i, uk3 uk3Var, long j2, kg6 kg6Var2, int i2, uk3 uk3Var2, long j3, long j4) {
        this.a = j;
        this.b = kg6Var;
        this.c = i;
        this.d = uk3Var;
        this.e = j2;
        this.f = kg6Var2;
        this.g = i2;
        this.h = uk3Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wc.class != obj.getClass()) {
            return false;
        }
        wc wcVar = (wc) obj;
        return this.a == wcVar.a && this.c == wcVar.c && this.e == wcVar.e && this.g == wcVar.g && this.i == wcVar.i && this.j == wcVar.j && this.b.equals(wcVar.b) && Objects.equals(this.d, wcVar.d) && Objects.equals(this.f, wcVar.f) && Objects.equals(this.h, wcVar.h);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
