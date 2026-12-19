package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

public final class fy3 extends go5 implements dy3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(fy3.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long i = ak.a.objectFieldOffset(fy3.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile = nk7.a;

    public final Object c(j21 j21Var) {
        boolean d = d();
        kr6 kr6Var = kr6.a;
        if (!d) {
            c90 a = vx7.a(tr8.a(j21Var));
            try {
                a(new ey3(this, a));
                Object q = a.q();
                c31 c31Var = c31.a;
                if (q != c31Var) {
                    q = kr6Var;
                }
                if (q == c31Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return kr6Var;
    }

    public final boolean d() {
        fy3 fy3Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = go5.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ak.a;
                    long j2 = go5.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 <= 1) {
                        fy3Var = this;
                        break;
                    }
                    fy3 fy3Var2 = this;
                    fy3Var = fy3Var2;
                    if (!unsafe2.compareAndSwapInt(fy3Var2, j2, intVolatile2, 1)) {
                        this = fy3Var;
                    }
                }
            } else {
                fy3Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(fy3Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(fy3Var, i, (Object) null);
                    return true;
                }
            }
            this = fy3Var;
        }
    }

    public final void e(Object obj) {
        while (true) {
            Unsafe unsafe = ak.a;
            if (Math.max(unsafe.getIntVolatile(this, go5.e), 0) != 0) {
                le6.f("This mutex is not locked");
                return;
            }
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            j01 j01Var = nk7.a;
            if (objectVolatile != j01Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ak.a;
                    fy3 fy3Var = this;
                    if (unsafe2.compareAndSwapObject(fy3Var, i, objectVolatile, j01Var)) {
                        fy3Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(fy3Var, j) != objectVolatile) {
                            this = fy3Var;
                            break;
                        }
                        this = fy3Var;
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(ea1.a(this));
        sb.append("[isLocked=");
        Unsafe unsafe = ak.a;
        sb.append(Math.max(unsafe.getIntVolatile(this, go5.e), 0) == 0);
        sb.append(",owner=");
        sb.append(unsafe.getObjectVolatile(this, i));
        sb.append(']');
        return sb.toString();
    }
}
