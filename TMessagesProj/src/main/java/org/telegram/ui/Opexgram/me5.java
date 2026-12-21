package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class me5 implements Serializable {
    public final Throwable a;

    public me5(Throwable th) {
        th.getClass();
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof me5) {
            return em2.a(this.a, ((me5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.a + ')';
    }
}
