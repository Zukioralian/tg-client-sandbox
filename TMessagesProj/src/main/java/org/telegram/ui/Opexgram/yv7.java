package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class yv7 extends xu7 implements Serializable {
    public final xu7 a;

    public yv7(xu7 xu7Var) {
        this.a = xu7Var;
    }

    @Override // xu7
    public final xu7 a() {
        return this.a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yv7) {
            return this.a.equals(((yv7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
