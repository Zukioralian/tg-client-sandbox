package org.telegram.ui.Opexgram;

public abstract class z0 extends wo2 implements j21, b31 {
    public final t21 d;

    public z0(t21 t21Var, boolean z) {
        super(z);
        y((io2) t21Var.get(ke2.c));
        this.d = t21Var.plus(this);
    }

    @Override // wo2
    public String D() {
        return super.D();
    }

    @Override // wo2
    public final void G(Object obj) {
        if (!(obj instanceof ux0)) {
            Q(obj);
        } else {
            ux0 ux0Var = (ux0) obj;
            P(ux0Var.a, ak.a.getIntVolatile(ux0Var, ux0.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(e31 e31Var, z0 z0Var, j42 j42Var) {
        e31[] modes = e31.values();
        int ordinal = 0;
        while (ordinal < modes.length && modes[ordinal] != e31Var) {
            ordinal++;
        }
        kr6 kr6Var = kr6.a;
        if (ordinal == 0) {
            try {
                wi7.a(tr8.a(((ju) j42Var).create(z0Var, this)), kr6Var);
                return;
            } catch (Throwable th) {
                resumeWith(new me5(th));
                throw th;
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                tr8.a(((ju) j42Var).create(z0Var, this)).resumeWith(kr6Var);
                return;
            }
            if (ordinal != 3) {
                throw new vx0();
            }
            try {
                t21 t21Var = this.d;
                Object c = qm7.c(t21Var, null);
                try {
                    jq6.a(2, j42Var);
                    Object invoke = j42Var.invoke(z0Var, this);
                    if (invoke != c31.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    qm7.a(t21Var, c);
                }
            } catch (Throwable th) {
                resumeWith(new me5(th));
            }
        }
    }

    @Override // b31
    public final t21 c() {
        return this.d;
    }

    @Override // j21
    public final t21 getContext() {
        return this.d;
    }

    @Override // wo2
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        Throwable a = ne5.a(obj);
        if (a != null) {
            obj = new ux0(a, false);
        }
        Object C = C(obj);
        if (C == zj7.b) {
            return;
        }
        g(C);
    }

    @Override // wo2
    public final void x(vx0 vx0Var) {
        c18.a(this.d, vx0Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
