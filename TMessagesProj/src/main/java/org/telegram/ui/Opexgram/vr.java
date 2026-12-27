package org.telegram.ui.Opexgram;
import java.util.HashMap;

public final class vr {
    public final pu0 a;
    public final HashMap b;

    public vr(pu0 pu0Var, HashMap hashMap) {
        this.a = pu0Var;
        this.b = hashMap;
    }

    public final long a(o05 o05Var, long j, int i) {
        long f = j - this.a.f();
        wr wrVar = (wr) this.b.get(o05Var);
        long j2 = wrVar.a;
        int exponent = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, exponent) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * exponent))), f), wrVar.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return this.a.equals(vrVar.a) && this.b.equals(vrVar.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
