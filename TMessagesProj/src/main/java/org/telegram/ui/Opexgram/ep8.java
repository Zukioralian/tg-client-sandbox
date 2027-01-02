package org.telegram.ui.Opexgram;

public abstract class ep8 {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:

        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ys1 ys1Var, boolean z) {
        try {
        int i;
        sr4 sr4Var = new sr4(16);
        boolean z2 = true;
        while (true) {
            sr4Var.K(8);
            if (!ys1Var.f(sr4Var.a, 0, 8, true)) {
                break;
            }
            long C = sr4Var.C();
            int m = sr4Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ys1Var.f(sr4Var.a, 8, 8, true)) {
                    break;
                }
                sr4Var.M(16);
                C = sr4Var.G();
                i = 16;
            }
            long j = i;
            if (C < j) {
                break;
            }
            int i2 = (int) (C - j);
            if (z2) {
                if (m != 1718909296 || i2 < 8) {
                    break;
                }
                sr4Var.K(4);
                ys1Var.a(0, 4, sr4Var.a);
                if (sr4Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                ys1Var.h(i2 - 4);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    ys1Var.h(i2);
                }
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
