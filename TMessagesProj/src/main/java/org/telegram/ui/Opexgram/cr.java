package org.telegram.ui.Opexgram;

public final class cr {
    public final int a;
    public final long b;

    public cr(int i, long j) {
        if (i == 0) {
            f67.j("Null status");
            throw null;
        }
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cr)) {
            return false;
        }
        cr crVar = (cr) obj;
        return yz4.c(this.a, crVar.a) && this.b == crVar.b;
    }

    public final int hashCode() {
        int E = (yz4.E(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        return E ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return x93.i(this.b, "}", sb);
    }
}
