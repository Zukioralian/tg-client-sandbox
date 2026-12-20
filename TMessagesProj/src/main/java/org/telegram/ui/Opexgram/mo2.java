package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class mo2 extends l03 implements ek1, hk2 {
    public wo2 d;

    @Override // hk2
    public final p14 b() {
        return null;
    }

    @Override // ek1
    public final void dispose() {
        mo2 mo2Var;
        Unsafe unsafe;
        long j;
        wo2 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof mo2) {
                if (v != this) {
                    return;
                }
                do {
                    unsafe = ak.a;
                    j = wo2.b;
                    if (unsafe.compareAndSwapObject(j2, j, v, zj7.g)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(j2, j) == v);
            } else {
                if (!(v instanceof hk2) || ((hk2) v).b() == null) {
                    return;
                }
                while (true) {
                    Object f = this.f();
                    if (f instanceof yb5) {
                        return;
                    }
                    if (f == this) {
                        return;
                    }
                    f.getClass();
                    l03 l03Var = (l03) f;
                    Unsafe unsafe2 = ak.a;
                    long j3 = l03.c;
                    yb5 yb5Var = (yb5) unsafe2.getObjectVolatile(l03Var, j3);
                    if (yb5Var == null) {
                        yb5Var = new yb5(l03Var);
                        unsafe2.putObjectVolatile(l03Var, j3, yb5Var);
                    }
                    yb5 yb5Var2 = yb5Var;
                    while (true) {
                        Unsafe unsafe3 = ak.a;
                        long j4 = l03.a;
                        mo2Var = this;
                        if (unsafe3.compareAndSwapObject(mo2Var, j4, f, yb5Var2)) {
                            l03Var.d();
                            return;
                        } else if (unsafe3.getObjectVolatile(mo2Var, j4) != f) {
                            break;
                        } else {
                            this = mo2Var;
                        }
                    }
                    this = mo2Var;
                }
            }
        }
    }

    @Override // hk2
    public final boolean isActive() {
        return true;
    }

    public final wo2 j() {
        wo2 wo2Var = this.d;
        if (wo2Var != null) {
            return wo2Var;
        }
        em2.c("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // l03
    public final String toString() {
        return getClass().getSimpleName() + '@' + ea1.a(this) + "[job@" + ea1.a(j()) + ']';
    }
}
