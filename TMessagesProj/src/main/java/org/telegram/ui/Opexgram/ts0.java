package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public final class ts0 extends mo2 {
    public final c90 e;

    public ts0(c90 c90Var) {
        this.e = c90Var;
    }

    @Override // mo2
    public final boolean k() {
        return true;
    }

    @Override // mo2
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        wo2 j = j();
        c90 c90Var = this.e;
        Throwable p = c90Var.p(j);
        if (c90Var.w()) {
            yj1 yj1Var = (yj1) c90Var.d;
            long j2 = yj1.l;
            loop0: while (true) {
                Object objectVolatile = ak.a.getObjectVolatile(yj1Var, j2);
                j01 j01Var = wi7.b;
                if (em2.a(objectVolatile, j01Var)) {
                    do {
                        unsafe = ak.a;
                        if (unsafe.compareAndSwapObject(yj1Var, yj1.l, j01Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(yj1Var, j2) == j01Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = ak.a;
                        if (unsafe2.compareAndSwapObject(yj1Var, yj1.l, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(yj1Var, j2) == objectVolatile);
                }
            }
        }
        c90Var.m(p);
        if (c90Var.w()) {
            return;
        }
        c90Var.n();
    }
}
