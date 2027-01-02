package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

public class l40 implements lb0 {
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(l40.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c;
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicLongFieldUpdater e;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long v;
    public static final /* synthetic */ long w;
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        try {
        Unsafe unsafe = ak.a;
        w = unsafe.objectFieldOffset(l40.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(l40.class, "receivers$volatile");
        t = unsafe.objectFieldOffset(l40.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(l40.class, "bufferEnd$volatile");
        l = unsafe.objectFieldOffset(l40.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(l40.class, "completedExpandBuffersAndPauseFlag$volatile");
        r = unsafe.objectFieldOffset(l40.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        v = unsafe.objectFieldOffset(l40.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(l40.class, Object.class, "receiveSegment$volatile");
        s = unsafe.objectFieldOffset(l40.class.getDeclaredField("receiveSegment$volatile"));
        n = unsafe.objectFieldOffset(l40.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(l40.class.getDeclaredField("_closeCause$volatile"));
        p = unsafe.objectFieldOffset(l40.class.getDeclaredField("closeHandler$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public l40(int i) {
        this.a = i;
        if (i < 0) {
            eu4.g(nv1.j(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        ud0 ud0Var = n40.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        ud0 ud0Var2 = new ud0(0L, null, this, 3);
        this.sendSegment$volatile = ud0Var2;
        this.receiveSegment$volatile = ud0Var2;
        if (v()) {
            ud0Var2 = n40.a;
            ud0Var2.getClass();
        }
        this.bufferEndSegment$volatile = ud0Var2;
        this._closeCause$volatile = n40.s;
    }

    public static boolean B(Object obj) {
        if (!(obj instanceof a90)) {
            h12.o(obj, "Unexpected waiter: ");
            return false;
        }
        a90 a90Var = (a90) obj;
        ud0 ud0Var = n40.a;
        j01 b2 = a90Var.b(kr6.a, null);
        if (b2 == null) {
            return false;
        }
        a90Var.e(b2);
        return true;
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof k40)) {
            if (!(obj instanceof a90)) {
                h12.o(obj, "Unexpected receiver type: ");
                return false;
            }
            a90 a90Var = (a90) obj;
            ud0 ud0Var = n40.a;
            j01 b2 = a90Var.b(obj2, null);
            if (b2 == null) {
                return false;
            }
            a90Var.e(b2);
            return true;
        }
        k40 k40Var = (k40) obj;
        c90 c90Var = k40Var.b;
        c90Var.getClass();
        k40Var.b = null;
        k40Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        ud0 ud0Var2 = n40.a;
        j01 b3 = c90Var.b(bool, null);
        if (b3 == null) {
            return false;
        }
        c90Var.e(b3);
        return true;
    }

    public final Object C(ud0 ud0Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = ud0Var.h;
        Object l2 = ud0Var.l(i);
        long j2 = w;
        if (l2 == null) {
            if (j >= (ak.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return n40.n;
                }
                if (ud0Var.k(i, l2, obj)) {
                    g();
                    return n40.m;
                }
            }
        } else if (l2 == n40.d && ud0Var.k(i, l2, n40.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            ud0Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l3 = ud0Var.l(i);
            if (l3 == null || l3 == n40.e) {
                if (j < (ak.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (ud0Var.k(i, l3, n40.h)) {
                        g();
                        return n40.o;
                    }
                } else {
                    if (obj == null) {
                        return n40.n;
                    }
                    if (ud0Var.k(i, l3, obj)) {
                        g();
                        return n40.m;
                    }
                }
            } else if (l3 != n40.d) {
                j01 j01Var = n40.j;
                if (l3 == j01Var) {
                    return n40.o;
                }
                if (l3 == n40.h) {
                    return n40.o;
                }
                if (l3 == n40.l) {
                    g();
                    return n40.o;
                }
                if (l3 != n40.g && ud0Var.k(i, l3, n40.f)) {
                    boolean z = l3 instanceof f07;
                    if (z) {
                        l3 = ((f07) l3).a;
                    }
                    if (B(l3)) {
                        ud0Var.o(i, n40.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        ud0Var.n(i, null);
                        return obj3;
                    }
                    ud0Var.o(i, j01Var);
                    ud0Var.i();
                    if (z) {
                        g();
                    }
                    return n40.o;
                }
            } else if (ud0Var.k(i, l3, n40.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i << 1);
                ud0Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int D(ud0 ud0Var, int i, Object obj, long j, Object obj2, boolean z) {
        ud0Var.n(i, obj);
        if (z) {
            return E(ud0Var, i, obj, j, obj2, z);
        }
        Object l2 = ud0Var.l(i);
        if (l2 == null) {
            if (b(j)) {
                if (ud0Var.k(i, null, n40.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (ud0Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l2 instanceof e07) {
            ud0Var.n(i, null);
            if (A(l2, obj)) {
                ud0Var.o(i, n40.i);
                return 0;
            }
            j01 j01Var = n40.k;
            if (ud0Var.h.getAndSet((i << 1) + 1, j01Var) == j01Var) {
                return 5;
            }
            ud0Var.m(i, true);
            return 5;
        }
        return E(ud0Var, i, obj, j, obj2, z);
    }

    public final int E(ud0 ud0Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l2 = ud0Var.l(i);
            if (l2 == null) {
                if (!b(j) || z) {
                    if (z) {
                        if (ud0Var.k(i, null, n40.j)) {
                            ud0Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (ud0Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (ud0Var.k(i, null, n40.d)) {
                    break;
                }
            } else {
                if (l2 != n40.e) {
                    j01 j01Var = n40.k;
                    if (l2 == j01Var) {
                        ud0Var.n(i, null);
                        return 5;
                    }
                    if (l2 == n40.h) {
                        ud0Var.n(i, null);
                        return 5;
                    }
                    if (l2 == n40.l) {
                        ud0Var.n(i, null);
                        t();
                        return 4;
                    }
                    ud0Var.n(i, null);
                    if (l2 instanceof f07) {
                        l2 = ((f07) l2).a;
                    }
                    if (A(l2, obj)) {
                        ud0Var.o(i, n40.i);
                        return 0;
                    }
                    if (ud0Var.h.getAndSet((i << 1) + 1, j01Var) != j01Var) {
                        ud0Var.m(i, true);
                    }
                    return 5;
                }
                if (ud0Var.k(i, l2, n40.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        l40 l40Var = this;
        if (l40Var.v()) {
            return;
        }
        while (l40Var.j() <= j) {
            l40Var = this;
        }
        int i = n40.c;
        int i2 = 0;
        while (true) {
            long j2 = r;
            if (i2 < i) {
                long j3 = l40Var.j();
                if (j3 == (ak.a.getLongVolatile(l40Var, j2) & 4611686018427387903L) && j3 == l40Var.j()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = ak.a;
                    long longVolatile = unsafe.getLongVolatile(l40Var, j2);
                    if (unsafe.compareAndSwapLong(l40Var, r, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        l40Var = this;
                    }
                }
                while (true) {
                    long j4 = l40Var.j();
                    Unsafe unsafe2 = ak.a;
                    long longVolatile2 = unsafe2.getLongVolatile(l40Var, j2);
                    long j5 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j4 == j5 && j4 == l40Var.j()) {
                        break;
                    }
                    if (z) {
                        l40Var = this;
                    } else {
                        l40Var = this;
                        unsafe2.compareAndSwapLong(l40Var, r, longVolatile2, j5 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = ak.a;
                    long longVolatile3 = unsafe3.getLongVolatile(l40Var, j2);
                    if (unsafe3.compareAndSwapLong(l40Var, r, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        l40Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[RETURN] */
    @Override // jo5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(j21 j21Var, Object obj) {
        Object obj2;
        Object obj3;
        Object q;
        Object obj4;
        String str = null;
        int i = 0;
        l40 l40Var = this;
        Unsafe unsafe = ak.a;
        long j = v;
        ud0 ud0Var = (ud0) unsafe.getObjectVolatile(l40Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(l40Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean r2 = l40Var.r(andIncrement, false);
            int i2 = n40.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = ud0Var.d;
            Object obj5 = c31.a;
            obj2 = kr6.a;
            if (j5 != j4) {
                ud0 i4 = l40Var.i(j4, ud0Var);
                if (i4 != null) {
                    ud0Var = i4;
                } else if (r2) {
                    Object x = x(j21Var, obj);
                    if (x == obj5) {
                        return x;
                    }
                }
            }
            int D = l40Var.D(ud0Var, i3, obj, j2, null, r2);
            if (D == 0) {
                ud0Var.b();
                return obj2;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    c90 a = vx7.a(tr8.a(j21Var));
                    try {
                        int D2 = D(ud0Var, i3, obj, j2, a, false);
                        if (D2 != 0) {
                            if (D2 == 1) {
                                obj3 = obj5;
                                a.resumeWith(obj2);
                            } else if (D2 != 2) {
                                if (D2 != 4) {
                                    String str2 = "unexpected";
                                    if (D2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    ud0Var.b();
                                    ud0 ud0Var2 = (ud0) ak.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean r3 = r(andIncrement2, false);
                                        int i5 = n40.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i5;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i6 = (int) (j6 % j7);
                                        if (ud0Var2.d != j8) {
                                            ud0 i7 = i(j8, ud0Var2);
                                            if (i7 != null) {
                                                str = str2;
                                                i = i6;
                                                ud0Var2 = i7;
                                            } else {
                                                if (r3) {
                                                    break;
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            }
                                        } else {
                                            str = str2;
                                            i = i6;
                                        }
                                        int D3 = D(ud0Var2, i, obj, j6, a, r3);
                                        if (D3 == 0) {
                                            ud0Var2.b();
                                            break;
                                        }
                                        if (D3 == 1) {
                                            break;
                                        }
                                        if (D3 != 2) {
                                            if (D3 == 3) {
                                                throw new IllegalStateException(str);
                                            }
                                            if (D3 != 4) {
                                                if (D3 == 5) {
                                                    ud0Var2.b();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < m()) {
                                                ud0Var2.b();
                                            }
                                        } else if (r3) {
                                            ud0Var2.i();
                                        } else {
                                            a.a(ud0Var2, i + i5);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < m()) {
                                        ud0Var.b();
                                    }
                                }
                                y(obj, a);
                            } else {
                                obj3 = obj5;
                                a.a(ud0Var, i3 + i2);
                            }
                            q = a.q();
                            obj4 = obj3;
                            if (q != obj4) {
                                q = obj2;
                            }
                            if (q != obj4) {
                                return q;
                            }
                        } else {
                            obj3 = obj5;
                            ud0Var.b();
                        }
                        a.resumeWith(obj2);
                        q = a.q();
                        obj4 = obj3;
                        if (q != obj4) {
                        }
                        if (q != obj4) {
                            break;
                        }
                    } catch (Throwable th) {
                        a.z();
                        throw th;
                    }
                } else if (D != 4) {
                    if (D == 5) {
                        ud0Var.b();
                    }
                    l40Var = this;
                } else {
                    if (j2 < m()) {
                        ud0Var.b();
                    }
                    Object x2 = x(j21Var, obj);
                    if (x2 == obj5) {
                        return x2;
                    }
                }
            } else if (r2) {
                ud0Var.i();
                Object x3 = x(j21Var, obj);
                if (x3 == obj5) {
                    return x3;
                }
            }
        }
        return obj2;
    }

    public final boolean b(long j) {
        return j < j() || j < m() + ((long) this.a);
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        l40 l40Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ak.a;
                long j4 = w;
                long longVolatile3 = unsafe4.getLongVolatile(l40Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                ud0 ud0Var = n40.a;
                if (unsafe4.compareAndSwapLong(l40Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                l40Var = this;
            }
        }
        j01 j01Var = n40.s;
        while (true) {
            Unsafe unsafe5 = ak.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, j01Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != j01Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ak.a;
                j3 = w;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ak.a;
                j = w;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        t();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = ak.a;
                long j6 = p;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                j01 j01Var2 = objectVolatile == null ? n40.q : n40.r;
                do {
                    unsafe2 = ak.a;
                    if (unsafe2.compareAndSwapObject(this, p, objectVolatile, j01Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                jq6.a(1, objectVolatile);
                ((v32) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override // lb0
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override // jo5
    public Object d(Object obj) {
        l40 l40Var = this;
        Unsafe unsafe = ak.a;
        long j = 1152921504606846975L;
        final long sendersAndCloseStatus = unsafe.getLongVolatile(l40Var, w);
        boolean z = !l40Var.r(sendersAndCloseStatus, false)
                && !l40Var.b(sendersAndCloseStatus & 1152921504606846975L);
        td0 td0Var = em2.a;
        if (z) {
            return td0Var;
        }
        Object obj2 = n40.j;
        ud0 ud0Var = (ud0) unsafe.getObjectVolatile(l40Var, v);
        while (true) {
            long andIncrement = b.getAndIncrement(l40Var);
            long j2 = andIncrement & j;
            boolean r2 = l40Var.r(andIncrement, false);
            int i = n40.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (ud0Var.d != j4) {
                ud0 i3 = l40Var.i(j4, ud0Var);
                if (i3 != null) {
                    ud0Var = i3;
                } else {
                    if (r2) {
                        return new sd0(l40Var.n());
                    }
                    j = 1152921504606846975L;
                }
            }
            int D = l40Var.D(ud0Var, i2, obj, j2, obj2, r2);
            kr6 kr6Var = kr6.a;
            if (D == 0) {
                ud0Var.b();
                return kr6Var;
            }
            if (D == 1) {
                return kr6Var;
            }
            if (D == 2) {
                if (r2) {
                    ud0Var.i();
                    return new sd0(n());
                }
                e07 e07Var = obj2 instanceof e07 ? (e07) obj2 : null;
                if (e07Var != null) {
                    e07Var.a(ud0Var, i2 + i);
                }
                ud0Var.i();
                return td0Var;
            }
            if (D == 3) {
                le6.f("unexpected");
                return null;
            }
            if (D == 4) {
                if (j2 < m()) {
                    ud0Var.b();
                }
                return new sd0(n());
            }
            if (D == 5) {
                ud0Var.b();
            }
            j = 1152921504606846975L;
            l40Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:

        r0 = (ud0) ((zy0) ak.a.getObjectVolatile(r0, zy0.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ud0 e(long j) {
        zy0 zy0Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ak.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, n);
        ud0 ud0Var = (ud0) unsafe2.getObjectVolatile(this, v);
        if (ud0Var.d > ((ud0) objectVolatile).d) {
            objectVolatile = ud0Var;
        }
        ud0 ud0Var2 = (ud0) unsafe2.getObjectVolatile(this, s);
        if (ud0Var2.d > ((ud0) objectVolatile).d) {
            objectVolatile = ud0Var2;
        }
        zy0 zy0Var2 = (zy0) objectVolatile;
        loop0: while (true) {
            zy0Var = zy0Var2;
            while (true) {
                int i = zy0.c;
                zy0Var.getClass();
                Object objectVolatile2 = ak.a.getObjectVolatile(zy0Var, zy0.a);
                j01 j01Var = qr4.a;
                if (objectVolatile2 == j01Var) {
                    break loop0;
                }
                zy0Var2 = (zy0) objectVolatile2;
                if (zy0Var2 == null) {
                    do {
                        unsafe = ak.a;
                        j3 = zy0.a;
                        if (unsafe.compareAndSwapObject(zy0Var, j3, (Object) null, j01Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(zy0Var, j3) == null);
                }
            }
        }
        ud0 ud0Var3 = (ud0) zy0Var;
        if (u()) {
            ud0 ud0Var4 = ud0Var3;
            loop3: do {
                int i2 = n40.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (ud0Var4.d * n40.b) + i2;
                    if (j2 < m()) {
                        break loop3;
                    }
                    while (true) {
                        Object l2 = ud0Var4.l(i2);
                        if (l2 != null && l2 != n40.e) {
                            if (l2 == n40.d) {
                                break loop3;
                            }
                        } else {
                            if (ud0Var4.k(i2, l2, n40.l)) {
                                ud0Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (ud0Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                f(j2);
            }
        }
        Object obj = null;
        loop6: for (ud0 ud0Var5 = ud0Var3; ud0Var5 != null; ud0Var5 = (ud0) ((zy0) ak.a.getObjectVolatile(ud0Var5, zy0.b))) {
            for (int i3 = n40.b - 1; -1 < i3; i3--) {
                if ((ud0Var5.d * n40.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object l3 = ud0Var5.l(i3);
                    if (l3 != null && l3 != n40.e) {
                        if (!(l3 instanceof f07)) {
                            if (!(l3 instanceof e07)) {
                                break;
                            }
                            if (ud0Var5.k(i3, l3, n40.l)) {
                                obj = rq8.a(obj, l3);
                                ud0Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (ud0Var5.k(i3, l3, n40.l)) {
                                obj = rq8.a(obj, ((f07) l3).a);
                                ud0Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (ud0Var5.k(i3, l3, n40.l)) {
                            ud0Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                z((e07) obj, true);
                return ud0Var3;
            }
            ArrayList arrayList = (ArrayList) obj;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                z((e07) arrayList.get(size), true);
            }
        }
        return ud0Var3;
    }

    public final void f(long j) {
        ud0 segment = (ud0) ak.a.getObjectVolatile(this, s);
        while (true) {
            final Unsafe unsafe = ak.a;
            final long receiversOffset = t;
            final long receivers = unsafe.getLongVolatile(this, receiversOffset);
            if (j < Math.max(this.a + receivers, j())) {
                return;
            }
            if (!unsafe.compareAndSwapLong(this, receiversOffset, receivers, receivers + 1)) {
                continue;
            }
            final long segmentSize = n40.b;
            final long segmentId = receivers / segmentSize;
            final int index = (int) (receivers % segmentSize);
            if (segment.d != segmentId) {
                final ud0 next = h(segmentId, segment);
                if (next == null) {
                    continue;
                }
                segment = next;
            }
            if (C(segment, index, receivers, null) != n40.o || receivers < o()) {
                segment.b();
            }
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ak.a;
        long j = n;
        ud0 ud0Var = (ud0) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / n40.b;
            if (o() <= andIncrement) {
                if (ud0Var.d < j2 && ud0Var.c() != null) {
                    w(j2, ud0Var);
                }
                p(1L);
                return;
            }
            if (ud0Var.d != j2) {
                m40 m40Var = m40.a;
                while (true) {
                    a = qr4.a(ud0Var, j2, m40Var);
                    if (m09.b(a)) {
                        break;
                    }
                    sm5 a2 = m09.a(a);
                    while (true) {
                        sm5 sm5Var = (sm5) ak.a.getObjectVolatile(this, j);
                        if (sm5Var.d >= a2.d) {
                            break;
                        }
                        if (a2.j()) {
                            do {
                                unsafe = ak.a;
                                if (unsafe.compareAndSwapObject(this, n, sm5Var, a2)) {
                                    if (sm5Var.f()) {
                                        sm5Var.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == sm5Var);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                ud0 ud0Var2 = null;
                if (m09.b(a)) {
                    t();
                    w(j2, ud0Var);
                    p(1L);
                } else {
                    ud0 ud0Var3 = (ud0) m09.a(a);
                    long j3 = ud0Var3.d;
                    if (j3 > j2) {
                        long j4 = n40.b * j3;
                        if (ak.a.compareAndSwapLong(this, l, 1 + andIncrement, j4)) {
                            p(j4 - andIncrement);
                        } else {
                            p(1L);
                        }
                    } else {
                        ud0Var2 = ud0Var3;
                    }
                }
                if (ud0Var2 != null) {
                    ud0Var = ud0Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % n40.b);
            Object l2 = ud0Var.l(i);
            boolean z = l2 instanceof e07;
            long j5 = t;
            if (!z || andIncrement < ak.a.getLongVolatile(this, j5) || !ud0Var.k(i, l2, n40.g)) {
                while (true) {
                    Object l3 = ud0Var.l(i);
                    if (!(l3 instanceof e07)) {
                        if (l3 != n40.j) {
                            if (l3 != null) {
                                if (l3 == n40.d || l3 == n40.h || l3 == n40.i || l3 == n40.k || l3 == n40.l) {
                                    break loop0;
                                } else if (l3 != n40.f) {
                                    h12.o(l3, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (ud0Var.k(i, l3, n40.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < ak.a.getLongVolatile(this, j5)) {
                        if (ud0Var.k(i, l3, new f07((e07) l3))) {
                            break loop0;
                        }
                    } else if (ud0Var.k(i, l3, n40.g)) {
                        if (B(l3)) {
                            ud0Var.o(i, n40.d);
                            break;
                        } else {
                            ud0Var.o(i, n40.j);
                            ud0Var.i();
                        }
                    }
                }
                p(1L);
            } else if (B(l2)) {
                ud0Var.o(i, n40.d);
                break;
            } else {
                ud0Var.o(i, n40.j);
                ud0Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c2, code lost:

        if (r8.f() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:

        r8.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ud0 h(long j, ud0 ud0Var) {
        Object a;
        ud0 ud0Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        ud0 ud0Var3 = n40.a;
        m40 m40Var = m40.a;
        loop0: while (true) {
            a = qr4.a(ud0Var, j, m40Var);
            if (m09.b(a)) {
                break;
            }
            sm5 a2 = m09.a(a);
            while (true) {
                Unsafe unsafe3 = ak.a;
                long j3 = s;
                sm5 sm5Var = (sm5) unsafe3.getObjectVolatile(this, j3);
                if (sm5Var.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe2 = ak.a;
                        if (unsafe2.compareAndSwapObject(this, s, sm5Var, a2)) {
                            if (sm5Var.f()) {
                                sm5Var.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == sm5Var);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        if (m09.b(a)) {
            t();
            if (ud0Var.d * n40.b < o()) {
                ud0Var.b();
                return null;
            }
        } else {
            ud0 ud0Var4 = (ud0) m09.a(a);
            long j4 = ud0Var4.d;
            if (!v() && j <= j() / n40.b) {
                while (true) {
                    Unsafe unsafe4 = ak.a;
                    long j5 = n;
                    sm5 sm5Var2 = (sm5) unsafe4.getObjectVolatile(this, j5);
                    if (sm5Var2.d >= j4 || !ud0Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = ak.a;
                        ud0Var2 = ud0Var4;
                        if (unsafe5.compareAndSwapObject(this, n, sm5Var2, ud0Var4)) {
                            if (sm5Var2.f()) {
                                sm5Var2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j5) != sm5Var2) {
                                break;
                            }
                            ud0Var4 = ud0Var2;
                        }
                    }
                    ud0Var4 = ud0Var2;
                }
            }
            ud0Var2 = ud0Var4;
            if (j4 <= j) {
                return ud0Var2;
            }
            long j6 = j4 * n40.b;
            do {
                unsafe = ak.a;
                j2 = t;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * n40.b < o()) {
                ud0Var2.b();
            }
        }
        return null;
    }

    public final ud0 i(long j, ud0 ud0Var) {
        Object a;
        ud0 ud0Var2;
        long j2;
        Unsafe unsafe;
        l40 l40Var = this;
        ud0 ud0Var3 = n40.a;
        m40 m40Var = m40.a;
        loop0: while (true) {
            a = qr4.a(ud0Var, j, m40Var);
            if (m09.b(a)) {
                break;
            }
            sm5 a2 = m09.a(a);
            while (true) {
                Unsafe unsafe2 = ak.a;
                long j3 = v;
                sm5 sm5Var = (sm5) unsafe2.getObjectVolatile(l40Var, j3);
                if (sm5Var.d >= a2.d) {
                    break loop0;
                }
                if (a2.j()) {
                    do {
                        unsafe = ak.a;
                        if (unsafe.compareAndSwapObject(l40Var, v, sm5Var, a2)) {
                            if (sm5Var.f()) {
                                sm5Var.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(l40Var, j3) == sm5Var);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        ud0 ud0Var4 = null;
        if (m09.b(a)) {
            l40Var.t();
            if (ud0Var.d * n40.b >= l40Var.m()) {
                return null;
            }
            ud0Var.b();
            return null;
        }
        ud0 ud0Var5 = (ud0) m09.a(a);
        long j4 = ud0Var5.d;
        if (j4 <= j) {
            return ud0Var5;
        }
        long j5 = j4 * n40.b;
        while (true) {
            Unsafe unsafe3 = ak.a;
            long j6 = w;
            long longVolatile = unsafe3.getLongVolatile(l40Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                ud0Var2 = ud0Var4;
                j2 = j4;
                break;
            }
            ud0Var2 = ud0Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(l40Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            l40Var = this;
            ud0Var4 = ud0Var2;
            j4 = j2;
        }
        if (j2 * n40.b >= m()) {
            return ud0Var2;
        }
        ud0Var5.b();
        return ud0Var2;
    }

    public final long j() {
        return ak.a.getLongVolatile(this, l);
    }

    public final Throwable k() {
        return (Throwable) ak.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        return k == null ? new uu0("Channel was closed") : k;
    }

    public final long m() {
        return ak.a.getLongVolatile(this, t);
    }

    public final Throwable n() {
        Throwable k = k();
        return k == null ? new vu0("Channel was closed") : k;
    }

    public final long o() {
        return ak.a.getLongVolatile(this, w) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ak.a.getLongVolatile(this, r) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0157, code lost:

        ak.a.compareAndSwapLong(r11, l40.t, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:

        r12 = (ud0) ((zy0) ak.a.getObjectVolatile(r12, zy0.b));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                e(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = ak.a;
                        long j2 = s;
                        ud0 ud0Var = (ud0) unsafe.getObjectVolatile(this, j2);
                        long m = m();
                        if (o() <= m) {
                            break;
                        }
                        long j3 = n40.b;
                        long j4 = m / j3;
                        if (ud0Var.d != j4 && (ud0Var = h(j4, ud0Var)) == null) {
                            if (((ud0) unsafe.getObjectVolatile(this, j2)).d < j4) {
                                break;
                            }
                        } else {
                            ud0Var.b();
                            int i2 = (int) (m % j3);
                            while (true) {
                                Object l2 = ud0Var.l(i2);
                                if (l2 == null || l2 == n40.e) {
                                    if (ud0Var.k(i2, l2, n40.h)) {
                                        g();
                                        break;
                                    }
                                } else {
                                    if (l2 == n40.d) {
                                        break;
                                    }
                                    if (l2 != n40.j) {
                                        if (l2 != n40.l) {
                                            if (l2 != n40.i) {
                                                if (l2 != n40.h) {
                                                    if (l2 == n40.g) {
                                                        break;
                                                    }
                                                    if (l2 != n40.f && m == m()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException(rq5.o(i, "unexpected close status: ").toString());
                }
                ud0 e2 = e(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i3 = n40.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (e2.d * n40.b) + i3;
                        while (true) {
                            Object l3 = e2.l(i3);
                            if (l3 == n40.i) {
                                break loop0;
                            }
                            if (l3 == n40.d) {
                                if (j5 < m()) {
                                    break loop0;
                                }
                                if (e2.k(i3, l3, n40.l)) {
                                    e2.n(i3, null);
                                    e2.i();
                                    break;
                                }
                            } else if (l3 != n40.e && l3 != null) {
                                if (!(l3 instanceof e07) && !(l3 instanceof f07)) {
                                    j01 j01Var = n40.g;
                                    if (l3 == j01Var || l3 == n40.f) {
                                        break loop0;
                                    }
                                    if (l3 != j01Var) {
                                        break;
                                    }
                                } else {
                                    if (j5 < m()) {
                                        break loop0;
                                    }
                                    e07 e07Var = l3 instanceof f07 ? ((f07) l3).a : (e07) l3;
                                    if (e2.k(i3, l3, n40.l)) {
                                        obj = rq8.a(obj, e07Var);
                                        e2.n(i3, null);
                                        e2.i();
                                        break;
                                    }
                                }
                            } else if (e2.k(i3, l3, n40.l)) {
                                e2.i();
                                break;
                            }
                        }
                        i3--;
                    }
                } while (e2 != null);
                if (obj != null) {
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            z((e07) arrayList.get(size), false);
                        }
                    } else {
                        z((e07) obj, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean s() {
        return r(ak.a.getLongVolatile(this, w), true);
    }

    public final void t() {
        r(ak.a.getLongVolatile(this, w), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0188, code lost:

        r3 = (ud0) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018f, code lost:

        if (r3 != null) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str = null;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = ak.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, w) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        int i = 0;
        List b2 = pv0.b(unsafe.getObjectVolatile(this, s), unsafe.getObjectVolatile(this, v), unsafe.getObjectVolatile(this, n));
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((ud0) obj) != n40.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            bq2.h();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ud0) next).d;
            do {
                Object next2 = it.next();
                long j2 = ((ud0) next2).d;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ud0 ud0Var = (ud0) next;
        long m = m();
        long o = o();
        loop2: while (true) {
            int i2 = n40.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (ud0Var.d * n40.b) + i3;
                if (j3 >= o && j3 >= m) {
                    break loop2;
                }
                Object l2 = ud0Var.l(i3);
                Object obj2 = ud0Var.h.get(i3 << 1);
                if (l2 instanceof a90) {
                    str = (j3 >= m || j3 < o) ? (j3 >= o || j3 < m) ? "cont" : "send" : "receive";
                } else if (l2 instanceof f07) {
                    str = "EB(" + l2 + ')';
                } else if (em2.a(l2, n40.f) || em2.a(l2, n40.g)) {
                    str = "resuming_sender";
                } else {
                    if (l2 != null && !l2.equals(n40.e) && !l2.equals(n40.i) && !l2.equals(n40.h) && !l2.equals(n40.k) && !l2.equals(n40.j) && !l2.equals(n40.l)) {
                        str = l2.toString();
                    }
                    i3++;
                }
                if (obj2 != null) {
                    sb.append("(" + str + ',' + obj2 + "),");
                } else {
                    sb.append(str + ',');
                }
                i3++;
            }
            i = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j = j();
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:

        if (r5.f() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:

        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(long j, ud0 segment) {
        ud0 next;
        while (segment.d < j && (next = (ud0) segment.c()) != null) {
            segment = next;
        }
        while (true) {
            while (segment.d() && (next = (ud0) segment.c()) != null) {
                segment = next;
            }
            while (true) {
                final Unsafe unsafe = ak.a;
                final long bufferEndSegmentOffset = n;
                final sm5 current = (sm5) unsafe.getObjectVolatile(this, bufferEndSegmentOffset);
                if (current.d >= segment.d) {
                    return;
                }
                if (!segment.j()) {
                    break;
                }
                while (true) {
                    final Unsafe casUnsafe = ak.a;
                    if (casUnsafe.compareAndSwapObject(this, n, current, segment)) {
                        if (current.f()) {
                            current.e();
                        }
                        return;
                    }
                    if (casUnsafe.getObjectVolatile(this, bufferEndSegmentOffset) != current) {
                        if (segment.f()) {
                            segment.e();
                        }
                        break;
                    }
                }
            }
        }
    }

    public final Object x(j21 j21Var, Object obj) {
        c90 c90Var = new c90(1, tr8.a(j21Var));
        c90Var.s();
        c90Var.resumeWith(new me5(n()));
        Object q = c90Var.q();
        return q == c31.a ? q : kr6.a;
    }

    public final void y(Object obj, c90 c90Var) {
        c90Var.resumeWith(new me5(n()));
    }

    public final void z(e07 e07Var, boolean z) {
        if (e07Var instanceof a90) {
            ((j21) e07Var).resumeWith(new me5(z ? l() : n()));
            return;
        }
        if (!(e07Var instanceof k40)) {
            h12.o(e07Var, "Unexpected waiter: ");
            return;
        }
        k40 k40Var = (k40) e07Var;
        c90 c90Var = k40Var.b;
        c90Var.getClass();
        k40Var.b = null;
        k40Var.a = n40.l;
        Throwable k = k40Var.c.k();
        if (k == null) {
            c90Var.resumeWith(Boolean.FALSE);
        } else {
            c90Var.resumeWith(new me5(k));
        }
    }
}
