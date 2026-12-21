package org.telegram.ui.Opexgram;

public abstract class eu7 {
    public boolean a(w2 w2Var, r2 r2Var, r2 r2Var2) {
        synchronized (w2Var) {
            if (w2Var.b != r2Var) {
                return false;
            }
            w2Var.b = r2Var2;
            return true;
        }
    }

    public boolean b(w2 w2Var, Object obj, Object obj2) {
        synchronized (w2Var) {
            if (w2Var.a != obj) {
                return false;
            }
            w2Var.a = obj2;
            return true;
        }
    }

    public boolean c(w2 w2Var, v2 v2Var, v2 v2Var2) {
        synchronized (w2Var) {
            if (w2Var.c != v2Var) {
                return false;
            }
            w2Var.c = v2Var2;
            return true;
        }
    }

    public void d(v2 v2Var, v2 v2Var2) {
        v2Var.b = v2Var2;
    }

    public void e(v2 v2Var, Thread thread) {
        v2Var.a = thread;
    }
}
