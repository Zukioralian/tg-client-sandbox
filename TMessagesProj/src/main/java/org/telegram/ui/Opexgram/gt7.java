package org.telegram.ui.Opexgram;

public final class gt7 extends s59 {
    @Override // s59
    public final at7 a(ky7 ky7Var) {
        at7 at7Var;
        at7 at7Var2 = at7.d;
        synchronized (ky7Var) {
            at7Var = ky7Var.b;
            if (at7Var != at7Var2) {
                ky7Var.b = at7Var2;
            }
        }
        return at7Var;
    }

    @Override // s59
    public final it7 b(ky7 ky7Var) {
        it7 it7Var;
        it7 it7Var2 = it7.c;
        synchronized (ky7Var) {
            it7Var = ky7Var.c;
            if (it7Var != it7Var2) {
                ky7Var.c = it7Var2;
            }
        }
        return it7Var;
    }

    @Override // s59
    public final void c(it7 it7Var, it7 it7Var2) {
        it7Var.b = it7Var2;
    }

    @Override // s59
    public final void d(it7 it7Var, Thread thread) {
        it7Var.a = thread;
    }

    @Override // s59
    public final boolean e(ky7 ky7Var, at7 at7Var, at7 at7Var2) {
        synchronized (ky7Var) {
            if (ky7Var.b != at7Var) {
                return false;
            }
            ky7Var.b = at7Var2;
            return true;
        }
    }

    @Override // s59
    public final boolean f(ot7 ot7Var, Object obj, Object obj2) {
        synchronized (ot7Var) {
            if (ot7Var.a != obj) {
                return false;
            }
            ot7Var.a = obj2;
            return true;
        }
    }

    @Override // s59
    public final boolean g(ot7 ot7Var, it7 it7Var, it7 it7Var2) {
        synchronized (ot7Var) {
            if (ot7Var.c != it7Var) {
                return false;
            }
            ot7Var.c = it7Var2;
            return true;
        }
    }
}
