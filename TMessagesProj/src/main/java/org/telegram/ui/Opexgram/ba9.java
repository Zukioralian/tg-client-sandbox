package org.telegram.ui.Opexgram;

public abstract class ba9 {
    public ll9 a(rl9 rl9Var) {
        ll9 ll9Var;
        ll9 ll9Var2 = ll9.d;
        synchronized (rl9Var) {
            ll9Var = rl9Var.b;
            if (ll9Var != ll9Var2) {
                rl9Var.b = ll9Var2;
            }
        }
        return ll9Var;
    }

    public pl9 b(rl9 rl9Var) {
        pl9 pl9Var;
        pl9 pl9Var2 = pl9.c;
        synchronized (rl9Var) {
            pl9Var = rl9Var.c;
            if (pl9Var != pl9Var2) {
                rl9Var.c = pl9Var2;
            }
        }
        return pl9Var;
    }

    public void c(pl9 pl9Var, pl9 pl9Var2) {
        pl9Var.b = pl9Var2;
    }

    public void d(pl9 pl9Var, Thread thread) {
        pl9Var.a = thread;
    }

    public boolean e(rl9 rl9Var, ll9 ll9Var, ll9 ll9Var2) {
        synchronized (rl9Var) {
            if (rl9Var.b != ll9Var) {
                return false;
            }
            rl9Var.b = ll9Var2;
            return true;
        }
    }

    public boolean f(rl9 rl9Var, Object obj, Object obj2) {
        synchronized (rl9Var) {
            if (rl9Var.a != obj) {
                return false;
            }
            rl9Var.a = obj2;
            return true;
        }
    }

    public boolean g(rl9 rl9Var, pl9 pl9Var, pl9 pl9Var2) {
        synchronized (rl9Var) {
            if (rl9Var.c != pl9Var) {
                return false;
            }
            rl9Var.c = pl9Var2;
            return true;
        }
    }
}
