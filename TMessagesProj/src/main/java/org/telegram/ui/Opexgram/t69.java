package org.telegram.ui.Opexgram;

public abstract class t69 {
    public void a(q99 q99Var, q99 q99Var2) {
        q99Var.b = q99Var2;
    }

    public void b(q99 q99Var, Thread thread) {
        q99Var.a = thread;
    }

    public boolean c(ue9 ue9Var, zl8 zl8Var, zl8 zl8Var2) {
        synchronized (ue9Var) {
            if (ue9Var.b != zl8Var) {
                return false;
            }
            ue9Var.b = zl8Var2;
            return true;
        }
    }

    public boolean d(ue9 ue9Var, Object obj, Object obj2) {
        synchronized (ue9Var) {
            if (ue9Var.a != obj) {
                return false;
            }
            ue9Var.a = obj2;
            return true;
        }
    }

    public boolean e(ue9 ue9Var, q99 q99Var, q99 q99Var2) {
        synchronized (ue9Var) {
            if (ue9Var.c != q99Var) {
                return false;
            }
            ue9Var.c = q99Var2;
            return true;
        }
    }
}
