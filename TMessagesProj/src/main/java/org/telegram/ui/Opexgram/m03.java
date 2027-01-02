package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public class m03 {
    public static final /* synthetic */ long a;
    static {
        try {
            a = ak.a.objectFieldOffset(m03.class.getDeclaredField("_cur$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ Object _cur$volatile = new o03(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            Unsafe unsafe = ak.a;
            long off = a;
            o03 cur = (o03) unsafe.getObjectVolatile(this, off);
            int ret = cur.a(runnable);
            if (ret == 0) {
                return true;
            }
            if (ret == 2) {
                return false;
            }
            if (ret == 1) {
                o03 next = cur.c();
                while (!unsafe.compareAndSwapObject(this, off, cur, next) && unsafe.getObjectVolatile(this, off) == cur) {
                }
            }
        }
    }

    public final void b() {
        while (true) {
            Unsafe unsafe = ak.a;
            long off = a;
            o03 cur = (o03) unsafe.getObjectVolatile(this, off);
            if (cur.b()) {
                return;
            }
            o03 next = cur.c();
            while (!unsafe.compareAndSwapObject(this, off, cur, next) && unsafe.getObjectVolatile(this, off) == cur) {
            }
        }
    }

    public final int c() {
        o03 cur = (o03) ak.a.getObjectVolatile(this, a);
        cur.getClass();
        long longVolatile = ak.a.getLongVolatile(cur, o03.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            Unsafe unsafe = ak.a;
            long off = a;
            o03 cur = (o03) unsafe.getObjectVolatile(this, off);
            Object d = cur.d();
            if (d != o03.e) {
                return d;
            }
            o03 next = cur.c();
            while (!unsafe.compareAndSwapObject(this, off, cur, next) && unsafe.getObjectVolatile(this, off) == cur) {
            }
        }
    }
}
