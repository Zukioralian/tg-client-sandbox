package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class xe5 extends cq4 implements Serializable {
    public final cq4 a;

    public xe5(cq4 cq4Var) {
        this.a = cq4Var;
    }

    @Override // cq4
    public final cq4 a() {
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
        if (obj instanceof xe5) {
            return this.a.equals(((xe5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a + ".reverse()";
    }
}
