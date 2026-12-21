package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public class m03 {
    public static final /* synthetic */ long a = ak.a.objectFieldOffset(m03.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new o03(8, false);

    public final boolean a(Runnable runnable) {
        m03 m03Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = a;
            o03 o03Var = (o03) unsafe.getObjectVolatile(this, j);
            int a2 = o03Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                o03 c = o03Var.c();
                while (true) {
                    Unsafe unsafe2 = ak.a;
                    m03Var = this;
                    if (!unsafe2.compareAndSwapObject(m03Var, a, o03Var, c) && unsafe2.getObjectVolatile(m03Var, j) == o03Var) {
                        this = m03Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                m03Var = this;
            }
            this = m03Var;
        }
    }

    public final void b() {
        m03 m03Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = a;
            o03 o03Var = (o03) unsafe.getObjectVolatile(this, j);
            if (o03Var.b()) {
                return;
            }
            o03 c = o03Var.c();
            while (true) {
                m03Var = this;
                if (!ak.a.compareAndSwapObject(m03Var, a, o03Var, c) && ak.a.getObjectVolatile(m03Var, j) == o03Var) {
                    this = m03Var;
                }
            }
            this = m03Var;
        }
    }

    public final int c() {
        o03 o03Var = (o03) ak.a.getObjectVolatile(this, a);
        o03Var.getClass();
        long longVolatile = ak.a.getLongVolatile(o03Var, o03.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        m03 m03Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = a;
            o03 o03Var = (o03) unsafe.getObjectVolatile(this, j);
            Object d = o03Var.d();
            if (d != o03.e) {
                return d;
            }
            o03 c = o03Var.c();
            while (true) {
                m03Var = this;
                if (!ak.a.compareAndSwapObject(m03Var, a, o03Var, c) && ak.a.getObjectVolatile(m03Var, j) == o03Var) {
                    this = m03Var;
                }
            }
            this = m03Var;
        }
    }
}
