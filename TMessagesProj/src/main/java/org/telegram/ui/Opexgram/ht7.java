package org.telegram.ui.Opexgram;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

public final class ht7 extends s59 {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(ot7.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ot7.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ot7.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(it7.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(it7.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                le6.i(e2);
            }
        } catch (PrivilegedActionException e3) {
            le6.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // s59
    public final at7 a(ky7 ky7Var) {
        at7 at7Var;
        at7 at7Var2 = at7.d;
        do {
            at7Var = ky7Var.b;
            if (at7Var2 == at7Var) {
                break;
            }
        } while (!e(ky7Var, at7Var, at7Var2));
        return at7Var;
    }

    @Override // s59
    public final it7 b(ky7 ky7Var) {
        it7 it7Var;
        it7 it7Var2 = it7.c;
        do {
            it7Var = ky7Var.c;
            if (it7Var2 == it7Var) {
                break;
            }
        } while (!g(ky7Var, it7Var, it7Var2));
        return it7Var;
    }

    @Override // s59
    public final void c(it7 it7Var, it7 it7Var2) {
        a.putObject(it7Var, f, it7Var2);
    }

    @Override // s59
    public final void d(it7 it7Var, Thread thread) {
        a.putObject(it7Var, e, thread);
    }

    @Override // s59
    public final boolean e(ky7 ky7Var, at7 at7Var, at7 at7Var2) {
        return u59.a(a, ky7Var, b, at7Var, at7Var2);
    }

    @Override // s59
    public final boolean f(ot7 ot7Var, Object obj, Object obj2) {
        return u59.a(a, ot7Var, d, obj, obj2);
    }

    @Override // s59
    public final boolean g(ot7 ot7Var, it7 it7Var, it7 it7Var2) {
        return u59.a(a, ot7Var, c, it7Var, it7Var2);
    }
}
