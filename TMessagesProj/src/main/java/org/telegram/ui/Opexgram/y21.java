package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

public final class y21 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(y21.class, "workerCtl$volatile");
    public static final /* synthetic */ long p;
    static {
        try {
            p = ak.a.objectFieldOffset(y21.class.getDeclaredField("workerCtl$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    public final c87 a;
    public final ca5 b;
    public z21 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ a31 l;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public y21(a31 a31Var, int i) {
        this.l = a31Var;
        setDaemon(true);
        setContextClassLoader(a31.class.getClassLoader());
        this.a = new c87();
        this.b = new ca5();
        this.c = z21.d;
        this.nextParkedWorker = a31.r;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final qd6 a(boolean z) {
        qd6 e;
        qd6 e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        z21 z21Var = this.c;
        a31 a31Var = this.l;
        qd6 qd6Var = null;
        c87 c87Var = this.a;
        z21 z21Var2 = z21.a;
        if (z21Var != z21Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = a31.n;
            do {
                j = atomicLongFieldUpdater.get(a31Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c87Var.getClass();
                    long j2 = c87.f;
                    loop1: while (true) {
                        unsafe = ak.a;
                        qd6 qd6Var2 = (qd6) unsafe.getObjectVolatile(c87Var, j2);
                        if (qd6Var2 == null || !qd6Var2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ak.a;
                            if (unsafe2.compareAndSwapObject(c87Var, c87.f, qd6Var2, (Object) null)) {
                                qd6Var = qd6Var2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(c87Var, j2) == qd6Var2);
                    }
                    int intVolatile = unsafe.getIntVolatile(c87Var, c87.e);
                    int intVolatile2 = unsafe.getIntVolatile(c87Var, c87.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ak.a.getIntVolatile(c87Var, c87.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        qd6 c = c87Var.c(intVolatile2, true);
                        if (c != null) {
                            qd6Var = c;
                            break;
                        }
                    }
                    if (qd6Var != null) {
                        return qd6Var;
                    }
                    qd6 qd6Var3 = (qd6) a31Var.f.d();
                    return qd6Var3 == null ? i(1) : qd6Var3;
                }
            } while (!a31.n.compareAndSet(a31Var, j, j - 4398046511104L));
            this.c = z21Var2;
        }
        if (z) {
            boolean z2 = d(a31Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            c87Var.getClass();
            qd6 qd6Var4 = (qd6) ak.a(c87.f, c87Var, null);
            if (qd6Var4 == null) {
                qd6Var4 = c87Var.b();
            }
            if (qd6Var4 != null) {
                return qd6Var4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            qd6 e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & ConnectionsManager.DEFAULT_DATACENTER_ID) % i;
    }

    public final qd6 e() {
        int d = d(2);
        a31 a31Var = this.l;
        c82 c82Var = a31Var.f;
        c82 c82Var2 = a31Var.e;
        if (d == 0) {
            qd6 qd6Var = (qd6) c82Var2.d();
            return qd6Var != null ? qd6Var : (qd6) c82Var.d();
        }
        qd6 qd6Var2 = (qd6) c82Var.d();
        return qd6Var2 != null ? qd6Var2 : (qd6) c82Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.l.d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(z21 z21Var) {
        z21 z21Var2 = this.c;
        boolean z = z21Var2 == z21.a;
        if (z) {
            a31.n.addAndGet(this.l, 4398046511104L);
        }
        if (z21Var2 != z21Var) {
            this.c = z21Var;
        }
        return z;
    }

    public final qd6 i(int i) {
        int i2;
        long j;
        qd6 qd6Var;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = a31.n;
        a31 a31Var = this.l;
        int i4 = (int) (atomicLongFieldUpdater.get(a31Var) & 2097151);
        qd6 qd6Var2 = null;
        if (i4 < 2) {
            return null;
        }
        int d = d(i4);
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        while (i5 < i4) {
            d++;
            if (d > i4) {
                d = 1;
            }
            y21 y21Var = (y21) a31Var.h.b(d);
            if (y21Var == null || y21Var == this) {
                i2 = i4;
            } else {
                c87 c87Var = y21Var.a;
                if (i3 == 3) {
                    qd6Var = c87Var.b();
                    i2 = i4;
                    j = 0;
                } else {
                    c87Var.getClass();
                    Unsafe unsafe2 = ak.a;
                    int intVolatile = unsafe2.getIntVolatile(c87Var, c87.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(c87Var, c87.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ak.a.getIntVolatile(c87Var, c87.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        qd6 c = c87Var.c(intVolatile, z);
                        if (c != null) {
                            qd6Var = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    qd6Var = qd6Var2;
                }
                ca5 ca5Var = this.b;
                if (qd6Var != null) {
                    ca5Var.a = qd6Var;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = c87.f;
                    while (true) {
                        qd6 qd6Var3 = (qd6) ak.a.getObjectVolatile(c87Var, j5);
                        if (qd6Var3 == null) {
                            break;
                        }
                        if (((qd6Var3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        ud6.f.getClass();
                        c87 c87Var2 = c87Var;
                        long nanoTime = System.nanoTime() - qd6Var3.a;
                        long j6 = ud6.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ak.a;
                            if (unsafe.compareAndSwapObject(c87Var2, c87.f, qd6Var3, (Object) null)) {
                                ca5Var.a = qd6Var3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(c87Var2, j5) == qd6Var3);
                        c87Var = c87Var2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    qd6 qd6Var4 = (qd6) ca5Var.a;
                    ca5Var.a = null;
                    return qd6Var4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            qd6Var2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:

        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0004, code lost:

        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0004, code lost:

        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z21 z21Var;
        loop0: while (true) {
            boolean z = false;
            while (a31.p.get(this.l) == 0) {
                z21 z21Var2 = this.c;
                z21 z21Var3 = z21.e;
                if (z21Var2 == z21Var3) {
                    break loop0;
                }
                qd6 a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    a31 a31Var = this.l;
                    this.d = 0L;
                    if (this.c == z21.c) {
                        this.c = z21.b;
                    }
                    if (a.b) {
                        if (h(z21.b) && !a31Var.e() && !a31Var.d(a31.n.get(a31Var))) {
                            a31Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        a31.n.addAndGet(a31Var, -2097152L);
                        if (this.c != z21Var3) {
                            this.c = z21.d;
                        }
                    } else {
                        try {
                            a.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.h = false;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        j01 j01Var = a31.r;
                        if (obj != j01Var) {
                            int i = -1;
                            ak.a.putIntVolatile(this, p, -1);
                            while (this.nextParkedWorker != a31.r) {
                                Unsafe unsafe = ak.a;
                                long j = p;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    a31 a31Var2 = this.l;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a31.p;
                                    if (atomicIntegerFieldUpdater.get(a31Var2) == 0) {
                                        z21 z21Var4 = this.c;
                                        z21 z21Var5 = z21.e;
                                        if (z21Var4 != z21Var5) {
                                            h(z21.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                z21Var = z21Var5;
                                                this.d = System.nanoTime() + this.l.c;
                                            } else {
                                                z21Var = z21Var5;
                                            }
                                            LockSupport.parkNanos(this.l.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                a31 a31Var3 = this.l;
                                                synchronized (a31Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(a31Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = a31.n;
                                                        if (((int) (atomicLongFieldUpdater.get(a31Var3) & 2097151)) > a31Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                a31Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(a31Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = a31Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    y21 y21Var = (y21) b;
                                                                    a31Var3.h.c(i2, y21Var);
                                                                    y21Var.f(i2);
                                                                    a31Var3.c(y21Var, andDecrement, i2);
                                                                }
                                                                a31Var3.h.c(andDecrement, null);
                                                                this.c = z21Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i = -1;
                                        }
                                    }
                                }
                            }
                        } else {
                            a31 a31Var4 = this.l;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = a31.l;
                            if (this.nextParkedWorker == j01Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(a31Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = a31Var4.h.b((int) (j2 & 2097151));
                                    a31 a31Var5 = a31Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(a31Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        a31Var4 = a31Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(z21.c);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.e);
                        this.e = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        h(z21.e);
    }
}
