package org.telegram.ui.Opexgram;
import android.content.Context;

public final class fr extends t41 {
    public final Context a;
    public final pu0 b;
    public final pu0 c;
    public final String d;

    public fr(Context context, pu0 pu0Var, pu0 pu0Var2, String str) {
        if (context == null) {
            f67.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (pu0Var == null) {
            f67.j("Null wallClock");
            throw null;
        }
        this.b = pu0Var;
        if (pu0Var2 == null) {
            f67.j("Null monotonicClock");
            throw null;
        }
        this.c = pu0Var2;
        if (str != null) {
            this.d = str;
        } else {
            f67.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t41) {
            fr frVar = (fr) ((t41) obj);
            if (this.a.equals(frVar.a) && this.b.equals(frVar.b) && this.c.equals(frVar.c) && this.d.equals(frVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return w80.m(sb, this.d, "}");
    }
}
