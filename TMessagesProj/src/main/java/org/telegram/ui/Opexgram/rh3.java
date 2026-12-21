package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Objects;

public final class rh3 {
    public final qj3 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final qh3 e;
    public final Bundle f;

    public rh3(qj3 qj3Var, int i, int i2, boolean z, qh3 qh3Var, Bundle bundle) {
        this.a = qj3Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = qh3Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rh3)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        rh3 rh3Var = (rh3) obj;
        qh3 qh3Var = rh3Var.e;
        qh3 qh3Var2 = this.e;
        return (qh3Var2 == null && qh3Var == null) ? this.a.equals(rh3Var.a) : Objects.equals(qh3Var2, qh3Var);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.e, this.a});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        qj3 qj3Var = this.a;
        sb.append(qj3Var.a.a);
        sb.append(", uid=");
        return rq5.p(qj3Var.a.c, "}", sb);
    }
}
