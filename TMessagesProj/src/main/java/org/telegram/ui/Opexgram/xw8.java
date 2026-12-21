package org.telegram.ui.Opexgram;

public abstract class xw8 {
    public static int a(cb0 cb0Var, int i, int i2, int i3) {
        wy8.g(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        fr8.a(fr8.a(i4, i5), 1 << i3);
        if (cb0Var.b() < i) {
            return -1;
        }
        int f = cb0Var.f(i);
        if (f == i4) {
            if (cb0Var.b() < i2) {
                return -1;
            }
            int f2 = cb0Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (cb0Var.b() < i3) {
                    return -1;
                }
                return cb0Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(cb0 cb0Var) {
        cb0Var.n(3);
        cb0Var.n(8);
        boolean e = cb0Var.e();
        boolean e2 = cb0Var.e();
        if (e) {
            cb0Var.n(5);
        }
        if (e2) {
            cb0Var.n(6);
        }
    }

    public static void c(cb0 cb0Var) {
        int i;
        int f;
        int f2 = cb0Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            cb0Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(cb0Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            cb0Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (cb0Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (cb0Var.e()) {
                    cb0Var.n(7);
                    f = 0;
                } else {
                    if (cb0Var.f(2) == 3 && cb0Var.f(i3) * i != 0) {
                        cb0Var.m();
                    }
                    f = cb0Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        cb0Var.m();
                    }
                    cb0Var.m();
                }
                if (f != 0 && f != 180 && cb0Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
