package org.telegram.ui.Opexgram;
import android.util.Pair;

public abstract class kg6 {
    public static final gg6 a = new gg6();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = et6.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public int b(Object obj) {
        return obj == x63.h ? 0 : -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, hg6 hg6Var, jg6 jg6Var, int i2, boolean z) {
        int i3 = f(i, hg6Var, false).c;
        if (m(i3, jg6Var, 0L).n != i) {
            return i + 1;
        }
        int e = e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m(e, jg6Var, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                le6.d();
                return 0;
            }
            if (i == c(z)) {
                return a(z);
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof kg6) {
                kg6 kg6Var = (kg6) obj;
                if (kg6Var.o() == o() && kg6Var.h() == h()) {
                    jg6 jg6Var = new jg6();
                    hg6 hg6Var = new hg6();
                    jg6 jg6Var2 = new jg6();
                    hg6 hg6Var2 = new hg6();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == kg6Var.a(true) && (c2 = c(true)) == kg6Var.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == kg6Var.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i2, hg6Var, true).equals(kg6Var.f(i2, hg6Var2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!m(i, jg6Var, 0L).equals(kg6Var.m(i, jg6Var2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public hg6 f(int i, hg6 hg6Var, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = x63.h;
        } else {
            num = null;
            obj = null;
        }
        t6 t6Var = t6.c;
        hg6Var.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return hg6Var;
    }

    public hg6 g(Object obj, hg6 hg6Var) {
        return f(b(obj), hg6Var, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        jg6 jg6Var = new jg6();
        hg6 hg6Var = new hg6();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, jg6Var, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, hg6Var, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(jg6 jg6Var, hg6 hg6Var, int i, long j) {
        Pair j2 = j(jg6Var, hg6Var, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(jg6 jg6Var, hg6 hg6Var, int i, long j, long j2) {
        wy8.j(i, o());
        m(i, jg6Var, j2);
        if (j == -9223372036854775807L) {
            j = jg6Var.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = jg6Var.m;
        f(i2, hg6Var, false);
        while (i2 < jg6Var.n && hg6Var.e != j) {
            int i3 = i2 + 1;
            if (f(i3, hg6Var, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, hg6Var, true);
        long j3 = j - hg6Var.e;
        long j4 = hg6Var.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = hg6Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                le6.d();
                return 0;
            }
            if (i == a(z)) {
                return c(z);
            }
        } else if (i == a(z)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return x63.h;
    }

    public jg6 m(int i, jg6 jg6Var, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, jg6 jg6Var) {
        m(i, jg6Var, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        return o() == 0;
    }
}
