package org.telegram.ui.Opexgram;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

public final class ol9 extends ba9 {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(rl9.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(rl9.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(rl9.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(pl9.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(pl9.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                le6.i(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            le6.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // ba9
    public final ll9 a(rl9 rl9Var) {
        ll9 ll9Var;
        ll9 ll9Var2 = ll9.d;
        do {
            ll9Var = rl9Var.b;
            if (ll9Var2 == ll9Var) {
                break;
            }
        } while (!e(rl9Var, ll9Var, ll9Var2));
        return ll9Var;
    }

    @Override // ba9
    public final pl9 b(rl9 rl9Var) {
        pl9 pl9Var;
        pl9 pl9Var2 = pl9.c;
        do {
            pl9Var = rl9Var.c;
            if (pl9Var2 == pl9Var) {
                break;
            }
        } while (!g(rl9Var, pl9Var, pl9Var2));
        return pl9Var;
    }

    @Override // ba9
    public final void c(pl9 pl9Var, pl9 pl9Var2) {
        a.putObject(pl9Var, f, pl9Var2);
    }

    @Override // ba9
    public final void d(pl9 pl9Var, Thread thread) {
        a.putObject(pl9Var, e, thread);
    }

    @Override // ba9
    public final boolean e(rl9 rl9Var, ll9 ll9Var, ll9 ll9Var2) {
        return fa9.a(a, rl9Var, b, ll9Var, ll9Var2);
    }

    @Override // ba9
    public final boolean f(rl9 rl9Var, Object obj, Object obj2) {
        return fa9.a(a, rl9Var, d, obj, obj2);
    }

    @Override // ba9
    public final boolean g(rl9 rl9Var, pl9 pl9Var, pl9 pl9Var2) {
        return fa9.a(a, rl9Var, c, pl9Var, pl9Var2);
    }
}
