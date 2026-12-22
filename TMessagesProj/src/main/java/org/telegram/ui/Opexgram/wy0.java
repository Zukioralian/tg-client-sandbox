package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

public final class wy0 extends cq4 implements Serializable {
    public final Comparator[] a;

    public wy0(i60 i60Var, i60 i60Var2) {
        this.a = new Comparator[]{i60Var, i60Var2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wy0) {
            return Arrays.equals(this.a, ((wy0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return w80.m(new StringBuilder("Ordering.compound("), Arrays.toString(this.a), ")");
    }
}
