package org.telegram.ui.Opexgram;

public final class l97 {
    public final byte a;
    public final long b;

    /* JADX WARN: Multi-variable type inference failed */
    public l97(int i, long j) {
        this.a = (byte) (i);
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l97)) {
            return false;
        }
        l97 l97Var = (l97) obj;
        return this.a == l97Var.a && this.b == l97Var.b;
    }

    public final int hashCode() {
        long j = this.b;
        return ((this.a ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append((int) this.a);
        sb.append(", eventTimestamp=");
        return x93.i(this.b, "}", sb);
    }
}
