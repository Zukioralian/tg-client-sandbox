package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class k21 extends ju {
    private final t21 _context;
    private transient j21 intercepted;

    public k21(j21 j21Var) {
        this(j21Var, j21Var != null ? j21Var.getContext() : null);
    }

    @Override // j21
    public t21 getContext() {
        t21 t21Var = this._context;
        t21Var.getClass();
        return t21Var;
    }

    public final j21 intercepted() {
        j21 j21Var = this.intercepted;
        if (j21Var != null) {
            return j21Var;
        }
        w21 w21Var = (w21) getContext().get(su0.b);
        j21 yj1Var = w21Var != null ? new yj1(w21Var, this) : this;
        this.intercepted = yj1Var;
        return yj1Var;
    }

    @Override // ju
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        j21 j21Var = this.intercepted;
        if (j21Var != null && j21Var != this) {
            r21 r21Var = getContext().get(su0.b);
            r21Var.getClass();
            yj1 yj1Var = (yj1) j21Var;
            do {
                unsafe = ak.a;
                j = yj1.l;
            } while (unsafe.getObjectVolatile(yj1Var, j) == wi7.b);
            Object objectVolatile = unsafe.getObjectVolatile(yj1Var, j);
            c90 c90Var = objectVolatile instanceof c90 ? (c90) objectVolatile : null;
            if (c90Var != null) {
                c90Var.n();
            }
        }
        this.intercepted = tx0.b;
    }

    public k21(j21 j21Var, t21 t21Var) {
        super(j21Var);
        this._context = t21Var;
    }
}
