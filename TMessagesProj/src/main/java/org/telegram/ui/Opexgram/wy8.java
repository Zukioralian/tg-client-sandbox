package org.telegram.ui.Opexgram;

public abstract class wy8 {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return e19.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return e19.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        bq2.j(rq5.o(i2, "negative size: "));
        return null;
    }

    public static void b(int i, String str, boolean z) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, Integer.valueOf(i)));
    }

    public static void c(int i, String str, boolean z, int i2) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void d(long j, String str, boolean z) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, Long.valueOf(j)));
    }

    public static void e(String str, long j, long j2, boolean z) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void f(String str, boolean z) {
        if (z) {
            return;
        }
        bq2.j(str);
    }

    public static void g(boolean z) {
        if (z) {
            return;
        }
        eu4.f();
    }

    public static void h(boolean z, String str, Comparable comparable) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, comparable));
    }

    public static void i(boolean z, String str, Object obj, Comparable comparable) {
        if (z) {
            return;
        }
        bq2.j(e19.a(str, obj, comparable));
    }

    public static void j(int i, int i2) {
        String a;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a = e19.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    bq2.j(rq5.o(i2, "negative size: "));
                    return;
                }
                a = e19.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(a);
        }
    }

    public static void k(Object obj) {
        obj.getClass();
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        f67.j(str);
    }

    public static void m(int i, int i2) {
        if (i < 0 || i > i2) {
            cn1.h(a(i, i2, "index"));
        }
    }

    public static void n(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? a(i, i3, "start index") : (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : e19.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        le6.f(str);
    }

    public static void p(boolean z) {
        if (z) {
            return;
        }
        le6.d();
    }
}
