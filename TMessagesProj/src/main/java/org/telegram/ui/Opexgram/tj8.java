package org.telegram.ui.Opexgram;

public abstract class tj8 {
    public static final void a(c90 c90Var, j21 j21Var, boolean z) {
        Object r = c90Var.r();
        Throwable f = c90Var.f(r);
        Object me5Var = f != null ? new me5(f) : c90Var.g(r);
        if (!z) {
            j21Var.resumeWith(me5Var);
            return;
        }
        j21Var.getClass();
        yj1 yj1Var = (yj1) j21Var;
        k21 k21Var = yj1Var.e;
        Object obj = yj1Var.h;
        t21 context = k21Var.getContext();
        Object c = qm7.c(context, obj);
        er6 c2 = c != qm7.a ? w08.c(k21Var, context, c) : null;
        try {
            k21Var.resumeWith(me5Var);
            if (c2 == null || c2.S()) {
                qm7.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                qm7.a(context, c);
            }
            throw th;
        }
    }
}
