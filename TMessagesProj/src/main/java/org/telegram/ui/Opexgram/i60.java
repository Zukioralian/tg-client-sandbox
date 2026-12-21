package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Arrays;

public final class i60 extends cq4 implements Serializable {
    public final f42 a;
    public final cq4 b;

    public i60(f42 f42Var, cq4 cq4Var) {
        this.a = f42Var;
        this.b = cq4Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        f42 f42Var = this.a;
        return this.b.compare(f42Var.apply(obj), f42Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) obj;
        return this.a.equals(i60Var.a) && this.b.equals(i60Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
