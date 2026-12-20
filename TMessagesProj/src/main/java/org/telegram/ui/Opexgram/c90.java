package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

public class c90 extends ak1 implements a90, d31, e07 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long l;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final j21 d;
    public final t21 e;

    static {
        Unsafe unsafe = ak.a;
        f = unsafe.objectFieldOffset(c90.class.getDeclaredField("_decisionAndIndex$volatile"));
        l = unsafe.objectFieldOffset(c90.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(c90.class.getDeclaredField("_parentHandle$volatile"));
    }

    public c90(int i, j21 j21Var) {
        super(i);
        this.d = j21Var;
        this.e = j21Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = x5.a;
    }

    public static Object D(r14 r14Var, Object obj, int i, l42 l42Var) {
        if (obj instanceof ux0) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (l42Var != null || (r14Var instanceof y80)) {
            return new sx0(obj, r14Var instanceof y80 ? (y80) r14Var : null, l42Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(r14 r14Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + r14Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, l42 l42Var) {
        B(obj, this.c, l42Var);
    }

    public final void B(Object obj, int i, l42 l42Var) {
        c90 c90Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = l;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof r14)) {
                c90 c90Var2 = this;
                if (objectVolatile instanceof g90) {
                    g90 g90Var = (g90) objectVolatile;
                    if (unsafe.compareAndSwapInt(g90Var, g90.c, 0, 1)) {
                        if (l42Var != null) {
                            c90Var2.k(l42Var, g90Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                h12.o(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((r14) objectVolatile, obj, i, l42Var);
            while (true) {
                Unsafe unsafe2 = ak.a;
                c90Var = this;
                if (unsafe2.compareAndSwapObject(c90Var, l, objectVolatile, D)) {
                    if (!c90Var.w()) {
                        c90Var.n();
                    }
                    c90Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(c90Var, j) != objectVolatile) {
                    break;
                } else {
                    this = c90Var;
                }
            }
            this = c90Var;
        }
    }

    public final void C(w21 w21Var) {
        j21 j21Var = this.d;
        yj1 yj1Var = j21Var instanceof yj1 ? (yj1) j21Var : null;
        B(kr6.a, (yj1Var != null ? yj1Var.d : null) == w21Var ? 4 : this.c, null);
    }

    public final j01 E(Object obj, l42 l42Var) {
        c90 c90Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = l;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof r14)) {
                return null;
            }
            Object D = D((r14) objectVolatile, obj, this.c, l42Var);
            while (true) {
                Unsafe unsafe2 = ak.a;
                c90Var = this;
                if (unsafe2.compareAndSwapObject(c90Var, l, objectVolatile, D)) {
                    boolean w = c90Var.w();
                    j01 j01Var = ve1.a;
                    if (!w) {
                        c90Var.n();
                    }
                    return j01Var;
                }
                if (unsafe2.getObjectVolatile(c90Var, j) != objectVolatile) {
                    break;
                }
                this = c90Var;
            }
            this = c90Var;
        }
    }

    @Override // e07
    public final void a(sm5 sm5Var, int i) {
        while (true) {
            Unsafe unsafe = ak.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                le6.f("invokeOnCancellation should be called at most once");
                return;
            }
            c90 c90Var = this;
            if (unsafe.compareAndSwapInt(c90Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                c90Var.v(sm5Var);
                return;
            }
            this = c90Var;
        }
    }

    @Override // a90
    public final j01 b(Object obj, l42 l42Var) {
        return E(obj, l42Var);
    }

    @Override // ak1
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        c90 c90Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = l;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof r14) {
                le6.f("Not completed");
                return;
            }
            if (objectVolatile instanceof ux0) {
                return;
            }
            if (objectVolatile instanceof sx0) {
                sx0 sx0Var = (sx0) objectVolatile;
                if (sx0Var.e != null) {
                    le6.f("Must be called at most once");
                    return;
                }
                sx0 a = sx0.a(sx0Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ak.a;
                    c90 c90Var2 = this;
                    if (unsafe2.compareAndSwapObject(c90Var2, l, objectVolatile, a)) {
                        y80 y80Var = sx0Var.b;
                        if (y80Var != null) {
                            c90Var2.j(y80Var, cancellationException);
                        }
                        l42 l42Var = sx0Var.c;
                        if (l42Var != null) {
                            c90Var2.k(l42Var, cancellationException, sx0Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(c90Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        c90Var = c90Var2;
                        break;
                    }
                    this = c90Var2;
                }
            } else {
                c90 c90Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                sx0 sx0Var2 = new sx0(objectVolatile, (y80) null, (l42) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    sx0 sx0Var3 = sx0Var2;
                    Unsafe unsafe3 = ak.a;
                    c90Var = c90Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(c90Var, l, objectVolatile, sx0Var3);
                    sx0Var2 = sx0Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(c90Var, j) != objectVolatile) {
                        break;
                    } else {
                        c90Var3 = c90Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = c90Var;
        }
    }

    @Override // ak1
    public final j21 d() {
        return this.d;
    }

    @Override // a90
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // ak1
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // ak1
    public final Object g(Object obj) {
        return obj instanceof sx0 ? ((sx0) obj).a : obj;
    }

    @Override // d31
    public final d31 getCallerFrame() {
        j21 j21Var = this.d;
        if (j21Var instanceof d31) {
            return (d31) j21Var;
        }
        return null;
    }

    @Override // j21
    public final t21 getContext() {
        return this.e;
    }

    @Override // ak1
    public final Object i() {
        return r();
    }

    public final void j(y80 y80Var, Throwable th) {
        try {
            y80Var.a(th);
        } catch (Throwable th2) {
            c18.a(this.e, new vx0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(l42 l42Var, Throwable th, Object obj) {
        t21 t21Var = this.e;
        try {
            l42Var.a(th, obj, t21Var);
        } catch (Throwable th2) {
            c18.a(t21Var, new vx0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(sm5 sm5Var, Throwable th) {
        t21 t21Var = this.e;
        int intVolatile = ak.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            le6.f("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            sm5Var.h(intVolatile, t21Var);
        } catch (Throwable th2) {
            c18.a(t21Var, new vx0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        c90 c90Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = l;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof r14)) {
                return false;
            }
            g90 g90Var = new g90(this, th, (objectVolatile instanceof y80) || (objectVolatile instanceof sm5));
            while (true) {
                Unsafe unsafe2 = ak.a;
                c90Var = this;
                if (unsafe2.compareAndSwapObject(c90Var, l, objectVolatile, g90Var)) {
                    r14 r14Var = (r14) objectVolatile;
                    if (r14Var instanceof y80) {
                        c90Var.j((y80) objectVolatile, th);
                    } else if (r14Var instanceof sm5) {
                        c90Var.l((sm5) objectVolatile, th);
                    }
                    if (!c90Var.w()) {
                        c90Var.n();
                    }
                    c90Var.o(c90Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(c90Var, j) != objectVolatile) {
                    break;
                }
                this = c90Var;
            }
            this = c90Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ak.a;
        long j = h;
        ek1 ek1Var = (ek1) unsafe.getObjectVolatile(this, j);
        if (ek1Var == null) {
            return;
        }
        ek1Var.dispose();
        unsafe.putObjectVolatile(this, j, q14.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ak.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    le6.f("Already resumed");
                    return;
                }
                boolean z = i == 4;
                j21 j21Var = this.d;
                if (!z && (j21Var instanceof yj1)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        yj1 yj1Var = (yj1) j21Var;
                        w21 w21Var = yj1Var.d;
                        t21 context = yj1Var.e.getContext();
                        if (w21Var.d(context)) {
                            w21Var.c(context, this);
                            return;
                        }
                        dq1 a = rf6.a();
                        if (a.c >= 4294967296L) {
                            li liVar = a.e;
                            if (liVar == null) {
                                liVar = new li();
                                a.e = liVar;
                            }
                            liVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            tj8.a(this, j21Var, true);
                            do {
                            } while (a.i());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                tj8.a(this, j21Var, z);
                return;
            }
            c90 c90Var = this;
            if (unsafe.compareAndSwapInt(c90Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = c90Var;
            }
        }
    }

    public Throwable p(wo2 wo2Var) {
        return wo2Var.getCancellationException();
    }

    public final Object q() {
        io2 io2Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ak.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    le6.f("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof ux0) {
                    throw ((ux0) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (io2Var = (io2) this.e.get(ke2.c)) == null || io2Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = io2Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            c90 c90Var = this;
            if (unsafe.compareAndSwapInt(c90Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((ek1) unsafe.getObjectVolatile(c90Var, h)) == null) {
                    c90Var.t();
                }
                if (w) {
                    c90Var.z();
                }
                return c31.a;
            }
            this = c90Var;
        }
    }

    public final Object r() {
        return ak.a.getObjectVolatile(this, l);
    }

    @Override // j21
    public final void resumeWith(Object obj) {
        Throwable a = ne5.a(obj);
        if (a != null) {
            obj = new ux0(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        ek1 t = t();
        if (t == null || (r() instanceof r14)) {
            return;
        }
        t.dispose();
        ak.a.putObjectVolatile(this, h, q14.a);
    }

    public final ek1 t() {
        io2 io2Var = (io2) this.e.get(ke2.c);
        if (io2Var == null) {
            return null;
        }
        ek1 b = ns8.b(io2Var, true, new ts0(this));
        while (true) {
            Unsafe unsafe = ak.a;
            long j = h;
            c90 c90Var = this;
            if (unsafe.compareAndSwapObject(c90Var, j, (Object) null, b) || unsafe.getObjectVolatile(c90Var, j) != null) {
                break;
            }
            this = c90Var;
        }
        return b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ea1.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof r14 ? "Active" : r instanceof g90 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ea1.a(this));
        return sb.toString();
    }

    public final void u(v32 v32Var) {
        v(new x80(v32Var, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bf, code lost:

        x(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c2, code lost:

        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(r14 r14Var) {
        r14 r14Var2;
        c90 c90Var;
        c90 c90Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ak.a;
            long j = l;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof x5) {
                while (true) {
                    Unsafe unsafe3 = ak.a;
                    c90 c90Var3 = this;
                    r14 r14Var3 = r14Var;
                    c90Var = c90Var3;
                    r14Var2 = r14Var3;
                    if (!unsafe3.compareAndSwapObject(c90Var3, l, objectVolatile, r14Var3)) {
                        if (unsafe3.getObjectVolatile(c90Var, j) != objectVolatile) {
                            break;
                        }
                        this = c90Var;
                        r14Var = r14Var2;
                    } else {
                        return;
                    }
                }
            } else {
                r14Var2 = r14Var;
                c90Var = this;
                if ((objectVolatile instanceof y80) || (objectVolatile instanceof sm5)) {
                    break;
                }
                if (objectVolatile instanceof ux0) {
                    ux0 ux0Var = (ux0) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ux0Var, ux0.b, 0, 1)) {
                        x(r14Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof g90) {
                        Throwable th = ux0Var.a;
                        if (r14Var2 instanceof y80) {
                            c90Var.j((y80) r14Var2, th);
                            return;
                        } else {
                            c90Var.l((sm5) r14Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof sx0) {
                    sx0 sx0Var = (sx0) objectVolatile;
                    if (sx0Var.b != null) {
                        x(r14Var2, objectVolatile);
                        throw null;
                    }
                    if (r14Var2 instanceof sm5) {
                        return;
                    }
                    y80 y80Var = (y80) r14Var2;
                    Throwable th2 = sx0Var.e;
                    if (th2 != null) {
                        c90Var.j(y80Var, th2);
                        return;
                    }
                    sx0 a = sx0.a(sx0Var, y80Var, null, 29);
                    do {
                        unsafe = ak.a;
                        if (unsafe.compareAndSwapObject(c90Var, l, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(c90Var, j) == objectVolatile);
                } else {
                    if (r14Var2 instanceof sm5) {
                        return;
                    }
                    sx0 sx0Var2 = new sx0(objectVolatile, (y80) r14Var2, (l42) null, (CancellationException) null, 28);
                    while (true) {
                        sx0 sx0Var3 = sx0Var2;
                        Unsafe unsafe4 = ak.a;
                        c90Var2 = c90Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(c90Var2, l, objectVolatile, sx0Var3);
                        sx0Var2 = sx0Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(c90Var2, j) != objectVolatile) {
                            break;
                        } else {
                            c90Var = c90Var2;
                        }
                    }
                    this = c90Var2;
                    r14Var = r14Var2;
                }
            }
            c90Var2 = c90Var;
            this = c90Var2;
            r14Var = r14Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ak.a.getObjectVolatile((yj1) this.d, yj1.l) != null;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:

        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:

        r9.n();
        r9.m(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:

        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:

        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z() {
        c90 c90Var;
        Unsafe unsafe;
        j21 j21Var = this.d;
        Throwable th = null;
        yj1 yj1Var = j21Var instanceof yj1 ? (yj1) j21Var : null;
        if (yj1Var == null) {
            return;
        }
        long j = yj1.l;
        loop0: while (true) {
            Object objectVolatile = ak.a.getObjectVolatile(yj1Var, j);
            j01 j01Var = wi7.b;
            if (objectVolatile != j01Var) {
                c90Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    h12.o(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ak.a;
                    if (unsafe.compareAndSwapObject(yj1Var, yj1.l, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(yj1Var, j) == objectVolatile);
                bq2.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ak.a;
                c90 c90Var2 = this;
                c90Var = c90Var2;
                if (unsafe2.compareAndSwapObject(yj1Var, yj1.l, j01Var, c90Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(yj1Var, j) != j01Var) {
                    break;
                } else {
                    this = c90Var;
                }
            }
            this = c90Var;
        }
    }
}
