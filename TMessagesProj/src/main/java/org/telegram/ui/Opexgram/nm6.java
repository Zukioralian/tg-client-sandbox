package org.telegram.ui.Opexgram;

public final class nm6 {
    public static final nm6 b;
    public static final String c;
    public final sj2 a;

    static {
        qj2 qj2Var = sj2.b;
        b = new nm6(gb5.e);
        String str = et6.a;
        c = "0";
    }

    public nm6(gb5 gb5Var) {
        this.a = sj2.q(gb5Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            sj2 sj2Var = this.a;
            if (i2 >= sj2Var.size()) {
                return false;
            }
            mm6 mm6Var = (mm6) sj2Var.get(i2);
            boolean[] zArr = mm6Var.e;
            int length = zArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (!zArr[i3]) {
                    i3++;
                } else if (mm6Var.b.c == i) {
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nm6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nm6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
