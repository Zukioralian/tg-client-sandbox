package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

public class go5 {
    public static final /* synthetic */ AtomicLongFieldUpdater b;
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final b90 a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        try {
        Unsafe unsafe = ak.a;
        f = unsafe.objectFieldOffset(go5.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(go5.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(go5.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(go5.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(go5.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(go5.class.getDeclaredField("_availablePermits$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public go5() {
        io5 io5Var = new io5(0L, null, 2);
        this.head$volatile = io5Var;
        this.tail$volatile = io5Var;
        this._availablePermits$volatile = 1;
        this.a = new b90((Object) this, (byte) 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:

        if (r5.f() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:

        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ey3 ey3Var) {
        Object a;
        kr6 kr6Var;
        long j;
        eo5 eo5Var;
        long j2;
        long j3;
        c90 c90Var = ey3Var.a;
        fy3 fy3Var = ey3Var.b;
        while (true) {
            int andDecrement = d.getAndDecrement(this);
            if (andDecrement <= 1) {
                byte b2 = 0;
                kr6 kr6Var2 = kr6.a;
                if (andDecrement > 0) {
                    fy3.h.set(fy3Var, null);
                    c90Var.B(kr6Var2, c90Var.c, new b90(new x0(fy3Var, ey3Var), b2));
                    return;
                }
                Unsafe unsafe = ak.a;
                long j4 = g;
                io5 io5Var = (io5) unsafe.getObjectVolatile(this, j4);
                long andIncrement = c.getAndIncrement(this);
                eo5 eo5Var2 = eo5.a;
                long j5 = andIncrement / ho5.f;
                while (true) {
                    a = qr4.a(io5Var, j5, eo5Var2);
                    if (m09.b(a)) {
                        kr6Var = kr6Var2;
                        break;
                    }
                    sm5 a2 = m09.a(a);
                    while (true) {
                        sm5 sm5Var = (sm5) ak.a.getObjectVolatile(this, j4);
                        kr6Var = kr6Var2;
                        j = j4;
                        if (sm5Var.d >= a2.d) {
                            break;
                        }
                        if (!a2.j()) {
                            break;
                        }
                        eo5Var = eo5Var2;
                        while (true) {
                            Unsafe unsafe2 = ak.a;
                            j2 = j5;
                            if (!unsafe2.compareAndSwapObject(this, g, sm5Var, a2)) {
                                j3 = j;
                                if (unsafe2.getObjectVolatile(this, j3) != sm5Var) {
                                    break;
                                }
                                j = j3;
                                j5 = j2;
                            } else if (sm5Var.f()) {
                                sm5Var.e();
                            }
                        }
                        j4 = j3;
                        eo5Var2 = eo5Var;
                        j5 = j2;
                        kr6Var2 = kr6Var;
                    }
                    kr6Var2 = kr6Var;
                    j4 = j;
                }
                io5 io5Var2 = (io5) m09.a(a);
                AtomicReferenceArray atomicReferenceArray = io5Var2.g;
                int i = (int) (andIncrement % ho5.f);
                while (!atomicReferenceArray.compareAndSet(i, null, ey3Var)) {
                    if (atomicReferenceArray.get(i) != null) {
                        j01 j01Var = ho5.b;
                        j01 j01Var2 = ho5.c;
                        while (!atomicReferenceArray.compareAndSet(i, j01Var, j01Var2)) {
                            kr6 kr6Var3 = kr6Var;
                            if (atomicReferenceArray.get(i) == j01Var) {
                                kr6Var = kr6Var3;
                            }
                        }
                        fy3.h.set(fy3Var, null);
                        c90Var.B(kr6Var, c90Var.c, new b90((Object) new x0(fy3Var, ey3Var), (byte) 0));
                        return;
                    }
                }
                ey3Var.a(io5Var2, i);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:

        if (r5.f() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:

        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Object a;
        boolean z;
        boolean z2;
        long j;
        long j2;
        go5 go5Var = this;
        do {
            int andIncrement = d.getAndIncrement(go5Var);
            boolean z3 = true;
            if (andIncrement >= 1) {
                while (true) {
                    Unsafe unsafe = ak.a;
                    long j3 = e;
                    int intVolatile = unsafe.getIntVolatile(go5Var, j3);
                    if (intVolatile <= 1 || unsafe.compareAndSwapInt(go5Var, j3, intVolatile, 1)) {
                        break;
                    } else {
                        go5Var = this;
                    }
                }
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe2 = ak.a;
            long j4 = f;
            io5 io5Var = (io5) unsafe2.getObjectVolatile(go5Var, j4);
            long andIncrement2 = b.getAndIncrement(go5Var);
            long j5 = andIncrement2 / ho5.f;
            fo5 fo5Var = fo5.a;
            while (true) {
                a = qr4.a(io5Var, j5, fo5Var);
                if (m09.b(a)) {
                    z = z3;
                    break;
                }
                sm5 a2 = m09.a(a);
                while (true) {
                    sm5 sm5Var = (sm5) ak.a.getObjectVolatile(go5Var, j4);
                    z = z3;
                    j = j4;
                    if (sm5Var.d >= a2.d) {
                        break;
                    }
                    if (!a2.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe3 = ak.a;
                        if (!unsafe3.compareAndSwapObject(go5Var, f, sm5Var, a2)) {
                            j2 = j;
                            if (unsafe3.getObjectVolatile(go5Var, j2) != sm5Var) {
                                break;
                            } else {
                                j = j2;
                            }
                        } else if (sm5Var.f()) {
                            sm5Var.e();
                        }
                    }
                    j4 = j2;
                    z3 = z;
                }
                z3 = z;
                j4 = j;
            }
            io5 io5Var2 = (io5) m09.a(a);
            AtomicReferenceArray atomicReferenceArray = io5Var2.g;
            io5Var2.b();
            boolean z4 = false;
            if (io5Var2.d <= j5) {
                int i = (int) (andIncrement2 % ho5.f);
                Object andSet = atomicReferenceArray.getAndSet(i, ho5.b);
                if (andSet == null) {
                    int i2 = ho5.a;
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (atomicReferenceArray.get(i) != ho5.c) {
                        }
                    }
                    j01 j01Var = ho5.b;
                    j01 j01Var2 = ho5.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i, j01Var, j01Var2)) {
                            if (atomicReferenceArray.get(i) != j01Var) {
                                break;
                            }
                        } else {
                            z4 = z;
                            break;
                        }
                    }
                    z2 = !z4;
                } else if (andSet != ho5.e) {
                    if (!(andSet instanceof a90)) {
                        h12.o(andSet, "unexpected: ");
                        return;
                    }
                    a90 a90Var = (a90) andSet;
                    j01 b2 = a90Var.b(kr6.a, go5Var.a);
                    if (b2 != null) {
                        a90Var.e(b2);
                    }
                }
                z2 = z;
                break;
            }
            z2 = false;
        } while (!z2);
    }
}
