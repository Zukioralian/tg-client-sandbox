package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class ne5 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof me5) {
            return ((me5) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ne5) {
            return em2.a(this.a, ((ne5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof me5) {
            return ((me5) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
