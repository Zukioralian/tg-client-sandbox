package org.telegram.ui.Opexgram;

public final class qr extends uz3 {
    public final tz3 a;
    public final sz3 b;

    public qr(tz3 tz3Var, sz3 sz3Var) {
        this.a = tz3Var;
        this.b = sz3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uz3) {
            uz3 uz3Var = (uz3) obj;
            tz3 tz3Var = this.a;
            if (tz3Var != null ? tz3Var.equals(((qr) uz3Var).a) : ((qr) uz3Var).a == null) {
                sz3 sz3Var = this.b;
                qr qrVar = (qr) uz3Var;
                if (sz3Var != null ? sz3Var.equals(qrVar.b) : qrVar.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        tz3 tz3Var = this.a;
        int hashCode = ((tz3Var == null ? 0 : tz3Var.hashCode()) ^ 1000003) * 1000003;
        sz3 sz3Var = this.b;
        return hashCode ^ (sz3Var != null ? sz3Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
