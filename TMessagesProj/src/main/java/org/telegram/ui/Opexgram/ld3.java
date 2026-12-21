package org.telegram.ui.Opexgram;
import android.net.Uri;

public final class ld3 {
    public static final String b;
    public final Uri a;

    static {
        String str = et6.a;
        b = "0";
    }

    public ld3(dq0 dq0Var) {
        this.a = dq0Var.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ld3) && this.a.equals(((ld3) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
