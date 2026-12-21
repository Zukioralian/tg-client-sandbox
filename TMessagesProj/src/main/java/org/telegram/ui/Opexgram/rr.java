package org.telegram.ui.Opexgram;

public final class rr {
    public final long a;
    public final zr b;
    public final hr c;

    public rr(long j, zr zrVar, hr hrVar) {
        this.a = j;
        this.b = zrVar;
        this.c = hrVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rr)) {
            return false;
        }
        rr rrVar = (rr) obj;
        return this.a == rrVar.a && this.b.equals(rrVar.b) && this.c.equals(rrVar.c);
    }

    public final int hashCode() {
        long j = this.a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
