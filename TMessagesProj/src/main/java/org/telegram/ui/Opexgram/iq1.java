package org.telegram.ui.Opexgram;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

public abstract class iq1 extends dq1 implements xe1 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ int p = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ak.a;
        n = unsafe.objectFieldOffset(iq1.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(iq1.class.getDeclaredField("_delayed$volatile"));
        l = unsafe.objectFieldOffset(iq1.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // xe1
    public ek1 a(long j, pg6 pg6Var, t21 t21Var) {
        return ac1.a.a(j, pg6Var, t21Var);
    }

    @Override // xe1
    public final void b(long j, c90 c90Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            eq1 eq1Var = new eq1(this, j2 + nanoTime, c90Var);
            p(nanoTime, eq1Var);
            c90Var.v(new x80(eq1Var, (byte) 2));
        }
    }

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        j(runnable);
    }

    @Override // dq1
    public final long h() {
        Unsafe unsafe;
        iq1 iq1Var;
        Unsafe unsafe2;
        Runnable runnable;
        gq1 gq1Var;
        j01 j01Var = lj7.b;
        long j = n;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ak.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof o03)) {
                        iq1Var = this;
                        if (objectVolatile == j01Var) {
                            break;
                        }
                        do {
                            unsafe2 = ak.a;
                            if (unsafe2.compareAndSwapObject(iq1Var, n, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(iq1Var, j) == objectVolatile);
                        this = iq1Var;
                    } else {
                        o03 o03Var = (o03) objectVolatile;
                        Object d = o03Var.d();
                        if (d != o03.e) {
                            Runnable runnable2 = (Runnable) d;
                            iq1Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        o03 c = o03Var.c();
                        while (true) {
                            Unsafe unsafe3 = ak.a;
                            iq1Var = this;
                            if (!unsafe3.compareAndSwapObject(iq1Var, n, objectVolatile, c) && unsafe3.getObjectVolatile(iq1Var, j) == objectVolatile) {
                                this = iq1Var;
                            }
                        }
                        this = iq1Var;
                    }
                } else {
                    iq1Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            li liVar = iq1Var.e;
            if (((liVar == null || liVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(iq1Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof o03) {
                        long longVolatile = unsafe2.getLongVolatile((o03) objectVolatile2, o03.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == j01Var) {
                        return Long.MAX_VALUE;
                    }
                }
                hq1 hq1Var = (hq1) unsafe.getObjectVolatile(iq1Var, h);
                if (hq1Var != null) {
                    synchronized (hq1Var) {
                        gq1[] gq1VarArr = hq1Var.a;
                        gq1Var = gq1VarArr != null ? gq1VarArr[0] : null;
                    }
                    if (gq1Var != null) {
                        long nanoTime = gq1Var.a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void j(Runnable runnable) {
        k();
        if (!l(runnable)) {
            zb1.r.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        gq1 gq1Var;
        hq1 hq1Var = (hq1) ak.a.getObjectVolatile(this, h);
        if (hq1Var == null || hq1Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (hq1Var) {
                gq1[] gq1VarArr = hq1Var.a;
                gq1 gq1Var2 = gq1VarArr != null ? gq1VarArr[0] : null;
                if (gq1Var2 != null) {
                    gq1Var = ((nanoTime - gq1Var2.a) > 0L ? 1 : ((nanoTime - gq1Var2.a) == 0L ? 0 : -1)) >= 0 ? l(gq1Var2) : false ? hq1Var.d(0) : null;
                }
            }
        } while (gq1Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        iq1 iq1Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ak.a;
            long j = n;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, l) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ak.a;
                    iq1 iq1Var2 = this;
                    runnable2 = runnable;
                    iq1Var = iq1Var2;
                    if (unsafe4.compareAndSwapObject(iq1Var2, n, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(iq1Var, j) == null) {
                        this = iq1Var;
                        runnable = runnable2;
                    }
                }
                this = iq1Var;
                runnable = runnable2;
            } else {
                iq1Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof o03) {
                    o03 o03Var = (o03) objectVolatile;
                    int a = o03Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        o03 c = o03Var.c();
                        do {
                            unsafe2 = ak.a;
                            if (!unsafe2.compareAndSwapObject(iq1Var, n, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(iq1Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = iq1Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == lj7.b) {
                        break;
                    }
                    o03 o03Var2 = new o03(8, true);
                    o03Var2.a((Runnable) objectVolatile);
                    o03Var2.a(runnable2);
                    do {
                        unsafe = ak.a;
                        if (unsafe.compareAndSwapObject(iq1Var, n, objectVolatile, o03Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(iq1Var, j) == objectVolatile);
                    this = iq1Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        li liVar = this.e;
        if (liVar != null ? liVar.isEmpty() : true) {
            Unsafe unsafe = ak.a;
            hq1 hq1Var = (hq1) unsafe.getObjectVolatile(this, h);
            if (hq1Var != null && hq1Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, n);
            if (objectVolatile != null) {
                if (objectVolatile instanceof o03) {
                    long longVolatile = unsafe.getLongVolatile((o03) objectVolatile, o03.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == lj7.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, gq1 gq1Var) {
        zb1.r.p(j, gq1Var);
    }

    public final void p(long j, gq1 gq1Var) {
        iq1 iq1Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ak.a;
        if (unsafe2.getIntVolatile(this, l) != 0) {
            iq1Var = this;
            c = 1;
        } else {
            hq1 hq1Var = (hq1) unsafe2.getObjectVolatile(this, j2);
            if (hq1Var == null) {
                hq1 hq1Var2 = new hq1();
                hq1Var2.c = j;
                while (true) {
                    unsafe = ak.a;
                    iq1Var = this;
                    if (unsafe.compareAndSwapObject(iq1Var, h, (Object) null, hq1Var2) || unsafe.getObjectVolatile(iq1Var, j2) != null) {
                        break;
                    } else {
                        this = iq1Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(iq1Var, j2);
                objectVolatile.getClass();
                hq1Var = (hq1) objectVolatile;
                unsafe2 = unsafe;
            } else {
                iq1Var = this;
            }
            c = gq1Var.c(j, hq1Var, iq1Var);
        }
        if (c != 0) {
            if (c == 1) {
                iq1Var.o(j, gq1Var);
                return;
            } else {
                if (c != 2) {
                    le6.f("unexpected result");
                    return;
                }
                return;
            }
        }
        hq1 hq1Var3 = (hq1) unsafe2.getObjectVolatile(iq1Var, j2);
        if (hq1Var3 != null) {
            synchronized (hq1Var3) {
                gq1[] gq1VarArr = hq1Var3.a;
                r12 = gq1VarArr != null ? gq1VarArr[0] : null;
            }
        }
        if (r12 != gq1Var || Thread.currentThread() == (m = iq1Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // dq1
    public void shutdown() {
        j01 j01Var;
        Unsafe unsafe;
        gq1 d;
        rf6.a.set(null);
        ak.a.putIntVolatile(this, l, 1);
        j01 j01Var2 = lj7.b;
        long j = n;
        loop0: while (true) {
            Object objectVolatile = ak.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                j01Var = j01Var2;
                if (!(objectVolatile instanceof o03)) {
                    if (objectVolatile == j01Var) {
                        break;
                    }
                    o03 o03Var = new o03(8, true);
                    o03Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ak.a;
                        if (unsafe.compareAndSwapObject(this, n, objectVolatile, o03Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    j01Var2 = j01Var;
                } else {
                    ((o03) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ak.a;
                    j01Var = j01Var2;
                    if (unsafe2.compareAndSwapObject(this, n, (Object) null, j01Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        j01Var2 = j01Var;
                    }
                }
                j01Var2 = j01Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            hq1 hq1Var = (hq1) ak.a.getObjectVolatile(this, h);
            if (hq1Var == null) {
                return;
            }
            synchronized (hq1Var) {
                d = hq1Var.b() > 0 ? hq1Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
