package org.telegram.ui.Opexgram;

public final class rr6 {
    public static qr6 a(Object obj) {
        w52 w52Var = (w52) obj;
        qr6 qr6Var = w52Var.unknownFields;
        if (qr6Var != qr6.f) {
            return qr6Var;
        }
        qr6 qr6Var2 = new qr6(0, new int[8], new Object[8], true);
        w52Var.unknownFields = qr6Var2;
        return qr6Var2;
    }

    public static boolean b(int i, fu fuVar, Object obj) {
        try {
        hv0 hv0Var = (hv0) fuVar.d;
        int i2 = fuVar.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            fuVar.C(0);
            ((qr6) obj).c(i3 << 3, Long.valueOf(hv0Var.n()));
            return true;
        }
        if (i4 == 1) {
            fuVar.C(1);
            ((qr6) obj).c((i3 << 3) | 1, Long.valueOf(hv0Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((qr6) obj).c((i3 << 3) | 2, fuVar.i());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw im2.b();
            }
            fuVar.C(5);
            ((qr6) obj).c((i3 << 3) | 5, Integer.valueOf(hv0Var.j()));
            return true;
        }
        qr6 qr6Var = new qr6(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new im2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (fuVar.d() != Integer.MAX_VALUE && b(i7, fuVar, qr6Var)) {
        }
        if (i6 != fuVar.a) {
            throw new im2("Protocol message end-group tag did not match expected tag.");
        }
        if (qr6Var.e) {
            qr6Var.e = false;
        }
        ((qr6) obj).c(i5 | 3, qr6Var);
        return true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
