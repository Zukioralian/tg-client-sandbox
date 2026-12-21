package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.List;

public final class hm6 {
    public static final String c;
    public static final String d;
    public final bm6 a;
    public final sj2 b;

    static {
        String str = et6.a;
        c = "0";
        d = "1";
    }

    public hm6(bm6 bm6Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= bm6Var.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = bm6Var;
        this.b = sj2.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hm6.class == obj.getClass()) {
            hm6 hm6Var = (hm6) obj;
            if (this.a.equals(hm6Var.a) && this.b.equals(hm6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public hm6(bm6 bm6Var, int i) {
        this(bm6Var, sj2.u(Integer.valueOf(i)));
    }
}
