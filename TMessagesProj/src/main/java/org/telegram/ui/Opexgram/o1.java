package org.telegram.ui.Opexgram;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

public final class o1 extends tt7 {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 0));
            }
            try {
                c = unsafe.objectFieldOffset(q1.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(q1.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(q1.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(p1.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(p1.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                le6.i(e2);
            }
        } catch (PrivilegedActionException e3) {
            le6.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // tt7
    public final boolean a(q1 q1Var, h1 h1Var, h1 h1Var2) {
        while (true) {
            Unsafe unsafe = a;
            long j = b;
            q1 q1Var2 = q1Var;
            h1 h1Var3 = h1Var;
            h1 h1Var4 = h1Var2;
            if (unsafe.compareAndSwapObject(q1Var2, j, h1Var3, h1Var4)) {
                return true;
            }
            if (unsafe.getObject(q1Var2, j) != h1Var3) {
                return false;
            }
            q1Var = q1Var2;
            h1Var = h1Var3;
            h1Var2 = h1Var4;
        }
    }

    @Override // tt7
    public final boolean b(q1 q1Var, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = a;
            long j = d;
            q1 q1Var2 = q1Var;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(q1Var2, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(q1Var2, j) != obj3) {
                return false;
            }
            q1Var = q1Var2;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // tt7
    public final boolean c(q1 q1Var, p1 p1Var, p1 p1Var2) {
        while (true) {
            Unsafe unsafe = a;
            long j = c;
            q1 q1Var2 = q1Var;
            p1 p1Var3 = p1Var;
            p1 p1Var4 = p1Var2;
            if (unsafe.compareAndSwapObject(q1Var2, j, p1Var3, p1Var4)) {
                return true;
            }
            if (unsafe.getObject(q1Var2, j) != p1Var3) {
                return false;
            }
            q1Var = q1Var2;
            p1Var = p1Var3;
            p1Var2 = p1Var4;
        }
    }

    @Override // tt7
    public final h1 d(q1 q1Var) {
        h1 h1Var;
        h1 h1Var2 = h1.d;
        do {
            h1Var = q1Var.b;
            if (h1Var2 == h1Var) {
                break;
            }
        } while (!a(q1Var, h1Var, h1Var2));
        return h1Var;
    }

    @Override // tt7
    public final p1 e(q1 q1Var) {
        p1 p1Var;
        p1 p1Var2 = p1.c;
        do {
            p1Var = q1Var.c;
            if (p1Var2 == p1Var) {
                break;
            }
        } while (!c(q1Var, p1Var, p1Var2));
        return p1Var;
    }

    @Override // tt7
    public final void f(p1 p1Var, p1 p1Var2) {
        a.putObject(p1Var, f, p1Var2);
    }

    @Override // tt7
    public final void g(p1 p1Var, Thread thread) {
        a.putObject(p1Var, e, thread);
    }
}
