package org.telegram.ui.Opexgram;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

public final class a31 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(a31.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(a31.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(a31.class, "_isTerminated$volatile");
    public static final j01 r = new j01("NOT_IN_STACK", (byte) 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final c82 e;
    public final c82 f;
    public final xd5 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public a31(int i, int i2, long j, String str) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            eu4.g(nv1.j(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            eu4.g(yz4.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            eu4.g(nv1.j(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            eu4.g(yz4.i(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new c82();
        this.f = new c82();
        this.h = new xd5((i + 1) << 1);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public final int a() {
        synchronized (this.h) {
            if (p.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.a) {
                return 0;
            }
            if (i >= this.b) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || this.h.b(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            y21 y21Var = new y21(this, i3);
            this.h.c(i3, y21Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            y21Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        qd6 td6Var;
        z21 z21Var;
        ud6.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof qd6) {
            td6Var = (qd6) runnable;
            td6Var.a = nanoTime;
            td6Var.b = z;
        } else {
            td6Var = new td6(nanoTime, z, runnable);
        }
        boolean z2 = td6Var.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = n;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        y21 y21Var = currentThread instanceof y21 ? (y21) currentThread : null;
        if (y21Var == null || y21Var.l != this) {
            y21Var = null;
        }
        if (y21Var != null && (z21Var = y21Var.c) != z21.e && (td6Var.b || z21Var != z21.b)) {
            y21Var.h = true;
            c87 c87Var = y21Var.a;
            c87Var.getClass();
            td6Var = (qd6) ak.a(c87.f, c87Var, td6Var);
            if (td6Var != null) {
                AtomicReferenceArray atomicReferenceArray = c87Var.a;
                if (c87Var.a() != 127) {
                    if (td6Var.b) {
                        c87.c.incrementAndGet(c87Var);
                    }
                    int intVolatile = ak.a.getIntVolatile(c87Var, c87.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, td6Var);
                    c87.b.incrementAndGet(c87Var);
                }
            }
            td6Var = null;
        }
        if (td6Var != null) {
            if (!(td6Var.b ? this.f.a(td6Var) : this.e.a(td6Var))) {
                throw new RejectedExecutionException(w80.m(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (e() || d(addAndGet)) {
                return;
            }
            e();
            return;
        }
        if (e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(y21 y21Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = y21Var.c();
                    while (true) {
                        if (c == r) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        y21 y21Var2 = (y21) c;
                        int b = y21Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = y21Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                a31 a31Var = this;
                if (atomicLongFieldUpdater.compareAndSet(a31Var, j, j3)) {
                    return;
                } else {
                    this = a31Var;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r1 == null) goto L37;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        qd6 qd6Var;
        if (p.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            y21 y21Var = currentThread instanceof y21 ? (y21) currentThread : null;
            if (y21Var == null || y21Var.l != this) {
                y21Var = null;
            }
            synchronized (this.h) {
                i = (int) (n.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    y21 y21Var2 = (y21) b;
                    if (y21Var2 != y21Var) {
                        while (y21Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(y21Var2);
                            y21Var2.join(10000L);
                        }
                        c87 c87Var = y21Var2.a;
                        c82 c82Var = this.f;
                        c87Var.getClass();
                        qd6 qd6Var2 = (qd6) ak.a(c87.f, c87Var, null);
                        if (qd6Var2 != null) {
                            c82Var.a(qd6Var2);
                        }
                        while (true) {
                            qd6 b2 = c87Var.b();
                            if (b2 == null) {
                                break;
                            } else {
                                c82Var.a(b2);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (y21Var != null) {
                    qd6Var = y21Var.a(true);
                }
                qd6Var = (qd6) this.e.d();
                if (qd6Var == null && (qd6Var = (qd6) this.f.d()) == null) {
                    break;
                }
                try {
                    qd6Var.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (y21Var != null) {
                y21Var.h(z21.e);
            }
            l.set(this, 0L);
            n.set(this, 0L);
        }
    }

    public final boolean d(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int a = a();
            if (a == 1 && i2 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        a31 a31Var;
        j01 j01Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l;
            long j = atomicLongFieldUpdater.get(this);
            y21 y21Var = (y21) this.h.b((int) (2097151 & j));
            if (y21Var == null) {
                y21Var = null;
                a31Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = y21Var.c();
                while (true) {
                    j01Var = r;
                    if (c == j01Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    y21 y21Var2 = (y21) c;
                    i = y21Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = y21Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    a31 a31Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(a31Var2, j, j2 | i);
                    a31Var = a31Var2;
                    if (compareAndSet) {
                        y21Var.g(j01Var);
                    }
                    this = a31Var;
                } else {
                    continue;
                }
            }
            if (y21Var == null) {
                return false;
            }
            if (y21.n.compareAndSet(y21Var, -1, 0)) {
                LockSupport.unpark(y21Var);
                return true;
            }
            this = a31Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        xd5 xd5Var = this.h;
        int a = xd5Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            y21 y21Var = (y21) xd5Var.b(i6);
            if (y21Var != null) {
                c87 c87Var = y21Var.a;
                c87Var.getClass();
                Object objectVolatile = ak.a.getObjectVolatile(c87Var, c87.f);
                int a2 = c87Var.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = y21Var.c.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(a2);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a2);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (a2 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(a2);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new vx0();
                    }
                    i5++;
                }
            }
        }
        long j = n.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ea1.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        xu0.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        xu0.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        xu0.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
