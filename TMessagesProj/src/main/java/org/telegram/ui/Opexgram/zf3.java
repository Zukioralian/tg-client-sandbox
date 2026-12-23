package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class zf3 {
    public final Bundle a;
    public wg3 b;

    public zf3(wg3 wg3Var, boolean z) {
        if (wg3Var == null) {
            bq2.j("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = wg3Var;
        bundle.putBundle("selector", wg3Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            wg3 b = wg3.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = wg3.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zf3) {
            zf3 zf3Var = (zf3) obj;
            a();
            wg3 wg3Var = this.b;
            zf3Var.a();
            if (wg3Var.equals(zf3Var.b) && b() == zf3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return this.b.hashCode() ^ (b() ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        this.b.a();
        sb.append(!this.b.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
