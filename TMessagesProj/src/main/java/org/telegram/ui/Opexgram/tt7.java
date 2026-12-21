package org.telegram.ui.Opexgram;

public abstract class tt7 {
    public boolean a(q1 q1Var, h1 h1Var, h1 h1Var2) {
        synchronized (q1Var) {
            if (q1Var.b != h1Var) {
                return false;
            }
            q1Var.b = h1Var2;
            return true;
        }
    }

    public boolean b(q1 q1Var, Object obj, Object obj2) {
        synchronized (q1Var) {
            if (q1Var.a != obj) {
                return false;
            }
            q1Var.a = obj2;
            return true;
        }
    }

    public boolean c(q1 q1Var, p1 p1Var, p1 p1Var2) {
        synchronized (q1Var) {
            if (q1Var.c != p1Var) {
                return false;
            }
            q1Var.c = p1Var2;
            return true;
        }
    }

    public h1 d(q1 q1Var) {
        h1 h1Var;
        h1 h1Var2 = h1.d;
        synchronized (q1Var) {
            h1Var = q1Var.b;
            if (h1Var != h1Var2) {
                q1Var.b = h1Var2;
            }
        }
        return h1Var;
    }

    public p1 e(q1 q1Var) {
        p1 p1Var;
        p1 p1Var2 = p1.c;
        synchronized (q1Var) {
            p1Var = q1Var.c;
            if (p1Var != p1Var2) {
                q1Var.c = p1Var2;
            }
        }
        return p1Var;
    }

    public void f(p1 p1Var, p1 p1Var2) {
        p1Var.b = p1Var2;
    }

    public void g(p1 p1Var, Thread thread) {
        p1Var.a = thread;
    }
}
