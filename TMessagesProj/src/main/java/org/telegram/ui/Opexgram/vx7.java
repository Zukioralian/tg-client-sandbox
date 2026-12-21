package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class vx7 {
    public static final c90 a(j21 j21Var) {
        Unsafe unsafe;
        c90 c90Var;
        c90 c90Var2;
        if (!(j21Var instanceof yj1)) {
            return new c90(1, j21Var);
        }
        yj1 yj1Var = (yj1) j21Var;
        long j = yj1.l;
        loop0: while (true) {
            unsafe = ak.a;
            Object objectVolatile = unsafe.getObjectVolatile(yj1Var, j);
            c90Var = null;
            j01 j01Var = wi7.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(yj1Var, j, j01Var);
                c90Var2 = null;
                break;
            }
            if (objectVolatile instanceof c90) {
                do {
                    unsafe = ak.a;
                    if (unsafe.compareAndSwapObject(yj1Var, yj1.l, objectVolatile, j01Var)) {
                        c90Var2 = (c90) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(yj1Var, j) == objectVolatile);
            } else if (objectVolatile != j01Var && !(objectVolatile instanceof Throwable)) {
                h12.o(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (c90Var2 != null) {
            long j2 = c90.l;
            Object objectVolatile2 = unsafe.getObjectVolatile(c90Var2, j2);
            if (!(objectVolatile2 instanceof sx0) || ((sx0) objectVolatile2).d == null) {
                unsafe.putIntVolatile(c90Var2, c90.f, 536870911);
                unsafe.putObjectVolatile(c90Var2, j2, x5.a);
                c90Var = c90Var2;
            } else {
                c90Var2.n();
            }
            if (c90Var != null) {
                return c90Var;
            }
        }
        return new c90(2, j21Var);
    }
}
