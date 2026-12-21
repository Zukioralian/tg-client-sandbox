package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class kx0 extends cq4 implements Serializable {
    public final mm a;

    public kx0(mm mmVar) {
        this.a = mmVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof kx0) && this.a == ((kx0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
