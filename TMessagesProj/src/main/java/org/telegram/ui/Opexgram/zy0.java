package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class zy0 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        try {
        Unsafe unsafe = ak.a;
        a = unsafe.objectFieldOffset(zy0.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(zy0.class.getDeclaredField("_prev$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public zy0(sm5 sm5Var) {
        this._prev$volatile = sm5Var;
    }

    public final void b() {
        ak.a.putObjectVolatile(this, b, (Object) null);
    }

    public final zy0 c() {
        Object objectVolatile = ak.a.getObjectVolatile(this, a);
        if (objectVolatile == qr4.a) {
            return null;
        }
        return (zy0) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        zy0 zy0Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ak.a;
            long j = b;
            zy0 zy0Var2 = (zy0) unsafe2.getObjectVolatile(this, j);
            while (zy0Var2 != null && zy0Var2.d()) {
                zy0Var2 = (zy0) ak.a.getObjectVolatile(zy0Var2, j);
            }
            zy0 c2 = c();
            c2.getClass();
            do {
                zy0Var = c2;
                if (!zy0Var.d()) {
                    break;
                } else {
                    c2 = zy0Var.c();
                }
            } while (c2 != null);
            outer:
            while (true) {
                Object objectVolatile = ak.a.getObjectVolatile(zy0Var, j);
                zy0 zy0Var3 = ((zy0) objectVolatile) == null ? null : zy0Var2;
                do {
                    unsafe = ak.a;
                    if (unsafe.compareAndSwapObject(zy0Var, b, objectVolatile, zy0Var3)) {
                        break outer;
                    }
                } while (unsafe.getObjectVolatile(zy0Var, j) == objectVolatile);
            }
            if (zy0Var2 != null) {
                unsafe.putObjectVolatile(zy0Var2, a, zy0Var);
            }
            if (!zy0Var.d() || zy0Var.c() == null) {
                if (zy0Var2 == null || !zy0Var2.d()) {
                    return;
                }
            }
        }
    }
}
