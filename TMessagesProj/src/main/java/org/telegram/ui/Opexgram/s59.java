package org.telegram.ui.Opexgram;

public abstract class s59 {
    public at7 a(ky7 ky7Var) {
        return (at7) ft7.d.getAndSet(ky7Var, at7.d);
    }

    public it7 b(ky7 ky7Var) {
        return (it7) ft7.c.getAndSet(ky7Var, it7.c);
    }

    public void c(it7 it7Var, it7 it7Var2) {
        ft7.b.lazySet(it7Var, it7Var2);
    }

    public void d(it7 it7Var, Thread thread) {
        ft7.a.lazySet(it7Var, thread);
    }

    public boolean e(ky7 ky7Var, at7 at7Var, at7 at7Var2) {
        return t59.a(ft7.d, ky7Var, at7Var, at7Var2);
    }

    public boolean f(ot7 ot7Var, Object obj, Object obj2) {
        return t59.a(ft7.e, ot7Var, obj, obj2);
    }

    public boolean g(ot7 ot7Var, it7 it7Var, it7 it7Var2) {
        return t59.a(ft7.c, ot7Var, it7Var, it7Var2);
    }
}
