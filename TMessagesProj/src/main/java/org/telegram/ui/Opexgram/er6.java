package org.telegram.ui.Opexgram;

public final class er6 extends mk5 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public er6(j21 j21Var, t21 t21Var) {
        super(j21Var, t21Var.get(fr6.a) == null ? t21Var.plus(fr6.a) : t21Var);
        fr6 fr6Var = fr6.a;
        this.f = new ThreadLocal();
        if (j21Var.getContext().get(su0.b) instanceof w21) {
            return;
        }
        Object c = qm7.c(t21Var, null);
        qm7.a(t21Var, c);
        T(t21Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(t21 t21Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new gr4(t21Var, obj));
    }

    @Override // mk5, wo2
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            gr4 gr4Var = (gr4) this.f.get();
            if (gr4Var != null) {
                qm7.a((t21) gr4Var.a, gr4Var.b);
            }
            this.f.remove();
        }
        Object a = l08.a(obj);
        j21 j21Var = this.e;
        t21 context = j21Var.getContext();
        Object c = qm7.c(context, null);
        er6 c2 = c != qm7.a ? w08.c(j21Var, context, c) : null;
        try {
            this.e.resumeWith(a);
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
