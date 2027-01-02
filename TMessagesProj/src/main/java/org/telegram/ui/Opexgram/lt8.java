package org.telegram.ui.Opexgram;
import java.util.List;

public abstract class lt8 {
    public static void a(ma6 ma6Var, int i, m01 m01Var) {
        long m = ma6Var.m(i);
        List s = ma6Var.s(m);
        if (s.isEmpty()) {
            return;
        }
        if (i == ma6Var.v() - 1) {
            le6.d();
            return;
        }
        long m2 = ma6Var.m(i + 1) - ma6Var.m(i);
        if (m2 > 0) {
            m01Var.accept(new p61(m, m2, s));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ma6 ma6Var, va6 va6Var, m01 m01Var) {
        int e;
        boolean z;
        int i = 0;
        long j = va6Var.b;
        if (j == -9223372036854775807L) {
            e = 0;
        } else {
            e = ma6Var.e(j);
            if (e == -1) {
                e = ma6Var.v();
            }
            if (e > 0 && ma6Var.m(e - 1) == j) {
                e--;
            }
        }
        if (j != -9223372036854775807L && e < ma6Var.v()) {
            List s = ma6Var.s(j);
            long m = ma6Var.m(e);
            if (!s.isEmpty()) {
                long j2 = va6Var.b;
                if (j2 < m) {
                    m01Var.accept(new p61(j2, m - j2, s));
                    z = true;
                    for (i = e; i < ma6Var.v(); i++) {
                        a(ma6Var, i, m01Var);
                    }
                    if (va6Var.a) {
                        return;
                    }
                    if (z) {
                        e--;
                    }
                    for (int i2 = 0; i2 < e; i2++) {
                        a(ma6Var, i2, m01Var);
                    }
                    if (z) {
                        m01Var.accept(new p61(ma6Var.m(e), j - ma6Var.m(e), ma6Var.s(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ma6Var.v()) {
        }
        if (va6Var.a) {
        }
    }
}
