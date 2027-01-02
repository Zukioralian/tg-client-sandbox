package org.telegram.ui.Opexgram;

public abstract class xq8 {
    public static void a(ce6 ce6Var, ce6 ce6Var2, int i) {
        if (ce6Var == null || ce6Var2 == null || ce6Var == ce6Var2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(ce6Var.f);
        n14 n14Var = ce6Var.e;
        n14 n14Var2 = ce6Var2.e;
        while (n14Var != n14Var2) {
            sb.append(((ce6) n14Var).f);
            n14 n14Var3 = n14Var.e;
            n14Var.e();
            n14Var = n14Var3;
        }
        ce6Var.f = sb.toString();
    }

    public static void b(n14 n14Var, n14 n14Var2) {
        ce6 ce6Var = null;
        ce6 ce6Var2 = null;
        int i = 0;
        while (n14Var != null) {
            if (n14Var instanceof ce6) {
                ce6Var2 = (ce6) n14Var;
                if (ce6Var == null) {
                    ce6Var = ce6Var2;
                }
                i = ce6Var2.f.length() + i;
            } else {
                a(ce6Var, ce6Var2, i);
                ce6Var = null;
                ce6Var2 = null;
                i = 0;
            }
            if (n14Var == n14Var2) {
                break;
            } else {
                n14Var = n14Var.e;
            }
        }
        a(ce6Var, ce6Var2, i);
    }
}
