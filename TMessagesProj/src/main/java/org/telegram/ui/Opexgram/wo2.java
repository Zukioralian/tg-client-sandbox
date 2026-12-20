package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

public abstract class wo2 implements io2, ys0 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ak.a;
        b = unsafe.objectFieldOffset(wo2.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(wo2.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wo2(boolean z) {
        this._state$volatile = z ? zj7.g : zj7.f;
    }

    public static vs0 E(l03 l03Var) {
        while (l03Var.i()) {
            l03Var = l03Var.h();
        }
        while (true) {
            l03Var = l03Var.g();
            if (!l03Var.i()) {
                if (l03Var instanceof vs0) {
                    return (vs0) l03Var;
                }
                if (l03Var instanceof p14) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (!(obj instanceof po2)) {
            return obj instanceof hk2 ? ((hk2) obj).isActive() ? "Active" : "New" : obj instanceof ux0 ? "Cancelled" : "Completed";
        }
        po2 po2Var = (po2) obj;
        return po2Var.d() ? "Cancelling" : po2Var.e() ? "Completing" : "Active";
    }

    public static CancellationException M(wo2 wo2Var, Throwable th) {
        wo2Var.getClass();
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new jo2(wo2Var.l(), th, wo2Var) : cancellationException;
    }

    public boolean A() {
        return this instanceof gy;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == zj7.a) {
                return false;
            }
            if (N == zj7.b) {
                return true;
            }
        } while (N == zj7.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == zj7.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ux0 ux0Var = obj instanceof ux0 ? (ux0) obj : null;
                throw new IllegalStateException(str, ux0Var != null ? ux0Var.a : null);
            }
        } while (N == zj7.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(p14 p14Var, Throwable th) {
        p14Var.c(new pw2(4), 4);
        Object f = p14Var.f();
        f.getClass();
        vx0 vx0Var = null;
        for (l03 l03Var = (l03) f; !l03Var.equals(p14Var); l03Var = l03Var.g()) {
            if ((l03Var instanceof mo2) && ((mo2) l03Var).k()) {
                try {
                    ((mo2) l03Var).l(th);
                } catch (Throwable th2) {
                    if (vx0Var != null) {
                        bn8.a(vx0Var, th2);
                    } else {
                        vx0Var = new vx0("Exception in completion handler " + l03Var + " for " + this, th2);
                    }
                }
            }
        }
        if (vx0Var != null) {
            x(vx0Var);
        }
        k(th);
    }

    public final void I(xo1 xo1Var) {
        p14 p14Var = new p14();
        Object gk2Var = xo1Var.a ? p14Var : new gk2(p14Var);
        while (true) {
            Unsafe unsafe = ak.a;
            long j = b;
            wo2 wo2Var = this;
            xo1 xo1Var2 = xo1Var;
            if (unsafe.compareAndSwapObject(wo2Var, j, xo1Var2, gk2Var) || unsafe.getObjectVolatile(wo2Var, j) != xo1Var2) {
                return;
            }
            this = wo2Var;
            xo1Var = xo1Var2;
        }
    }

    public final void J(mo2 mo2Var) {
        mo2 mo2Var2;
        wo2 wo2Var;
        p14 p14Var = new p14();
        Unsafe unsafe = ak.a;
        unsafe.putObjectVolatile(p14Var, l03.b, mo2Var);
        long j = l03.a;
        unsafe.putObjectVolatile(p14Var, j, mo2Var);
        loop0: while (true) {
            if (mo2Var.f() != mo2Var) {
                mo2Var2 = mo2Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ak.a;
                mo2Var2 = mo2Var;
                if (unsafe2.compareAndSwapObject(mo2Var2, l03.a, mo2Var, p14Var)) {
                    p14Var.e(mo2Var2);
                    break loop0;
                }
                wo2Var = this;
                mo2Var = mo2Var2;
                if (unsafe2.getObjectVolatile(mo2Var2, j) != mo2Var2) {
                    break;
                } else {
                    this = wo2Var;
                }
            }
            this = wo2Var;
        }
        l03 g = mo2Var2.g();
        while (true) {
            Unsafe unsafe3 = ak.a;
            long j2 = b;
            wo2 wo2Var2 = this;
            if (unsafe3.compareAndSwapObject(wo2Var2, j2, mo2Var2, g) || unsafe3.getObjectVolatile(wo2Var2, j2) != mo2Var2) {
                return;
            } else {
                this = wo2Var2;
            }
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof xo1;
        long j = b;
        if (!z) {
            wo2 wo2Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof gk2)) {
                return 0;
            }
            p14 p14Var = ((gk2) obj2).a;
            do {
                wo2 wo2Var2 = wo2Var;
                unsafe = ak.a;
                Object obj3 = obj2;
                boolean compareAndSwapObject = unsafe.compareAndSwapObject(wo2Var2, b, obj3, p14Var);
                wo2Var = wo2Var2;
                obj2 = obj3;
                if (compareAndSwapObject) {
                    return 1;
                }
            } while (unsafe.getObjectVolatile(wo2Var, j) == obj2);
            return -1;
        }
        if (((xo1) obj).a) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = ak.a;
            wo2 wo2Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(wo2Var3, b, obj4, zj7.g)) {
                return 1;
            }
            if (unsafe2.getObjectVolatile(wo2Var3, j) != obj4) {
                return -1;
            }
            this = wo2Var3;
            obj = obj4;
        }
    }

    public final Object N(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof hk2)) {
            return zj7.a;
        }
        if ((!(obj instanceof xo1) && !(obj instanceof mo2)) || (obj instanceof vs0) || (obj2 instanceof ux0)) {
            wo2 wo2Var = this;
            hk2 hk2Var = (hk2) obj;
            p14 u = wo2Var.u(hk2Var);
            if (u == null) {
                return zj7.c;
            }
            po2 po2Var = hk2Var instanceof po2 ? (po2) hk2Var : null;
            if (po2Var == null) {
                po2Var = new po2(u, null);
            }
            po2 po2Var2 = po2Var;
            synchronized (po2Var2) {
                if (po2Var2.e()) {
                    return zj7.a;
                }
                ak.a.putIntVolatile(po2Var2, po2.c, 1);
                if (po2Var2 != hk2Var) {
                    do {
                        unsafe = ak.a;
                        j = b;
                        wo2 wo2Var2 = wo2Var;
                        wo2Var = wo2Var2;
                        if (!unsafe.compareAndSwapObject(wo2Var2, j, hk2Var, po2Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(wo2Var, j) == hk2Var);
                    return zj7.c;
                }
                boolean d = po2Var2.d();
                ux0 ux0Var = obj2 instanceof ux0 ? (ux0) obj2 : null;
                if (ux0Var != null) {
                    po2Var2.a(ux0Var.a);
                }
                Throwable c2 = d ? null : po2Var2.c();
                if (c2 != null) {
                    wo2Var.F(u, c2);
                }
                vs0 E = E(u);
                if (E != null && wo2Var.O(po2Var2, E, obj2)) {
                    return zj7.b;
                }
                u.c(new pw2(2), 2);
                vs0 E2 = E(u);
                return (E2 == null || !wo2Var.O(po2Var2, E2, obj2)) ? wo2Var.p(po2Var2, obj2) : zj7.b;
            }
        }
        hk2 hk2Var2 = (hk2) obj;
        Object ik2Var = obj2 instanceof hk2 ? new ik2((hk2) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ak.a;
            long j2 = b;
            wo2 wo2Var3 = this;
            if (unsafe2.compareAndSwapObject(wo2Var3, j2, hk2Var2, ik2Var)) {
                wo2Var3.G(obj2);
                wo2Var3.n(hk2Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(wo2Var3, j2) != hk2Var2) {
                return zj7.c;
            }
            this = wo2Var3;
        }
    }

    public final boolean O(po2 po2Var, vs0 vs0Var, Object obj) {
        while (ns8.b(vs0Var.e, false, new oo2(this, po2Var, vs0Var, obj)) == q14.a) {
            vs0Var = E(vs0Var);
            if (vs0Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // io2
    public final us0 attachChild(ys0 ys0Var) {
        wo2 wo2Var;
        vs0 vs0Var = new vs0(ys0Var);
        vs0Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof xo1) {
                xo1 xo1Var = (xo1) v;
                if (xo1Var.a) {
                    while (true) {
                        Unsafe unsafe = ak.a;
                        long j = b;
                        wo2Var = this;
                        if (unsafe.compareAndSwapObject(wo2Var, j, v, vs0Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(wo2Var, j) == v) {
                            this = wo2Var;
                        }
                    }
                } else {
                    wo2Var = this;
                    wo2Var.I(xo1Var);
                }
                this = wo2Var;
            } else {
                wo2Var = this;
                boolean z = v instanceof hk2;
                q14 q14Var = q14.a;
                if (!z) {
                    Object v2 = wo2Var.v();
                    ux0 ux0Var = v2 instanceof ux0 ? (ux0) v2 : null;
                    vs0Var.l(ux0Var != null ? ux0Var.a : null);
                    return q14Var;
                }
                p14 b2 = ((hk2) v).b();
                if (b2 == null) {
                    wo2Var.J((mo2) v);
                    this = wo2Var;
                } else if (!b2.c(vs0Var, 7)) {
                    boolean c2 = b2.c(vs0Var, 3);
                    Object v3 = wo2Var.v();
                    if (v3 instanceof po2) {
                        r0 = ((po2) v3).c();
                    } else {
                        ux0 ux0Var2 = v3 instanceof ux0 ? (ux0) v3 : null;
                        if (ux0Var2 != null) {
                            r0 = ux0Var2.a;
                        }
                    }
                    vs0Var.l(r0);
                    if (c2) {
                        break loop0;
                    }
                    return q14Var;
                }
            }
        }
        return vs0Var;
    }

    public final Object await(j21 j21Var) {
        return h(j21Var);
    }

    @Override // io2
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new jo2(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // t21
    public final Object fold(Object obj, j42 j42Var) {
        return j42Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override // t21
    public final r21 get(s21 s21Var) {
        return v08.a(this, s21Var);
    }

    @Override // io2
    public final CancellationException getCancellationException() {
        Object v = v();
        if (!(v instanceof po2)) {
            if (!(v instanceof hk2)) {
                return v instanceof ux0 ? M(this, ((ux0) v).a) : new jo2(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            h12.o(this, "Job is still new or active: ");
            return null;
        }
        Throwable c2 = ((po2) v).c();
        if (c2 == null) {
            h12.o(this, "Job is still new or active: ");
            return null;
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        CancellationException cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        return cancellationException == null ? new jo2(concat, c2, this) : cancellationException;
    }

    @Override // io2
    public final xq5 getChildren() {
        return new dr5(new so2(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object v = v();
        if (v instanceof hk2) {
            le6.f("This job has not completed yet");
            return null;
        }
        ux0 ux0Var = v instanceof ux0 ? (ux0) v : null;
        if (ux0Var != null) {
            return ux0Var.a;
        }
        return null;
    }

    @Override // r21
    public final s21 getKey() {
        return ke2.c;
    }

    public final Object h(j21 j21Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof hk2)) {
                if (v instanceof ux0) {
                    throw ((ux0) v).a;
                }
                return zj7.a(v);
            }
        } while (K(v) < 0);
        no2 no2Var = new no2(tr8.a(j21Var), this);
        no2Var.s();
        no2Var.v(new x80(ns8.b(this, true, new te5(no2Var)), (byte) 2));
        return no2Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:

        if (r0 != zj7.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        wo2 wo2Var;
        j01 j01Var;
        Object obj2;
        Object obj3 = zj7.a;
        if (t()) {
            do {
                Object v = v();
                if (!(v instanceof hk2) || ((v instanceof po2) && ((po2) v).e())) {
                    obj3 = zj7.a;
                    break;
                }
                obj3 = N(v, new ux0(o(obj), false));
            } while (obj3 == zj7.c);
        }
        if (obj3 == zj7.a) {
            Throwable th = null;
            loop1: while (true) {
                Object v2 = this.v();
                if (!(v2 instanceof po2)) {
                    if (!(v2 instanceof hk2)) {
                        wo2Var = this;
                        obj2 = zj7.d;
                        break;
                    }
                    if (th == null) {
                        th = this.o(obj);
                    }
                    hk2 hk2Var = (hk2) v2;
                    if (hk2Var.isActive()) {
                        p14 u = this.u(hk2Var);
                        if (u == null) {
                            wo2Var = this;
                        } else {
                            po2 po2Var = new po2(u, th);
                            while (true) {
                                Unsafe unsafe = ak.a;
                                long j = b;
                                wo2Var = this;
                                if (unsafe.compareAndSwapObject(wo2Var, j, hk2Var, po2Var)) {
                                    wo2Var.F(u, th);
                                    obj2 = zj7.a;
                                    break loop1;
                                }
                                if (unsafe.getObjectVolatile(wo2Var, j) == hk2Var) {
                                    this = wo2Var;
                                }
                            }
                        }
                        this = wo2Var;
                    } else {
                        wo2Var = this;
                        obj2 = wo2Var.N(v2, new ux0(th, false));
                        if (obj2 == zj7.a) {
                            h12.o(v2, "Cannot happen in ");
                            return false;
                        }
                        if (obj2 != zj7.c) {
                            break;
                        }
                        this = wo2Var;
                    }
                } else {
                    synchronized (v2) {
                        if (ak.a.getObjectVolatile((po2) v2, po2.b) == zj7.e) {
                            j01Var = zj7.d;
                        } else {
                            boolean d = ((po2) v2).d();
                            if (th == null) {
                                th = this.o(obj);
                            }
                            ((po2) v2).a(th);
                            Throwable c2 = d ? null : ((po2) v2).c();
                            if (c2 != null) {
                                this.F(((po2) v2).a, c2);
                            }
                            j01Var = zj7.a;
                        }
                    }
                    wo2Var = this;
                    obj3 = j01Var;
                }
            }
            obj3 = obj2;
        } else {
            wo2Var = this;
        }
        if (obj3 != zj7.a && obj3 != zj7.b) {
            if (obj3 == zj7.d) {
                return false;
            }
            wo2Var.f(obj3);
            return true;
        }
        return true;
    }

    @Override // io2
    public final ek1 invokeOnCompletion(boolean z, boolean z2, v32 v32Var) {
        return z(z2, z ? new om2(v32Var) : new pm2(v32Var));
    }

    @Override // io2
    public final boolean isActive() {
        Object v = v();
        return (v instanceof hk2) && ((hk2) v).isActive();
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override // io2
    public final Object join(j21 j21Var) {
        Object v;
        kr6 kr6Var;
        do {
            v = v();
            boolean z = v instanceof hk2;
            kr6Var = kr6.a;
            if (!z) {
                ns8.a(j21Var.getContext());
                return kr6Var;
            }
        } while (K(v) < 0);
        c90 c90Var = new c90(1, tr8.a(j21Var));
        c90Var.s();
        c90Var.v(new x80(ns8.b(this, true, new ue5(c90Var)), (byte) 2));
        Object q = c90Var.q();
        c31 c31Var = c31.a;
        if (q != c31Var) {
            q = kr6Var;
        }
        return q == c31Var ? q : kr6Var;
    }

    public final boolean k(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        us0 us0Var = (us0) ak.a.getObjectVolatile(this, a);
        return (us0Var == null || us0Var == q14.a) ? z : us0Var.a(th) || z;
    }

    public String l() {
        return "Job was cancelled";
    }

    public boolean m(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return i(th) && s();
    }

    @Override // t21
    public final t21 minusKey(s21 s21Var) {
        return v08.b(this, s21Var);
    }

    public final void n(hk2 hk2Var, Object obj) {
        Unsafe unsafe = ak.a;
        long j = a;
        us0 us0Var = (us0) unsafe.getObjectVolatile(this, j);
        if (us0Var != null) {
            us0Var.dispose();
            unsafe.putObjectVolatile(this, j, q14.a);
        }
        vx0 vx0Var = null;
        ux0 ux0Var = obj instanceof ux0 ? (ux0) obj : null;
        Throwable th = ux0Var != null ? ux0Var.a : null;
        if (hk2Var instanceof mo2) {
            try {
                ((mo2) hk2Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new vx0("Exception in completion handler " + hk2Var + " for " + this, th2));
                return;
            }
        }
        p14 b2 = hk2Var.b();
        if (b2 != null) {
            b2.c(new pw2(1), 1);
            Object f = b2.f();
            f.getClass();
            for (l03 l03Var = (l03) f; !l03Var.equals(b2); l03Var = l03Var.g()) {
                if (l03Var instanceof mo2) {
                    try {
                        ((mo2) l03Var).l(th);
                    } catch (Throwable th3) {
                        if (vx0Var != null) {
                            bn8.a(vx0Var, th3);
                        } else {
                            vx0Var = new vx0("Exception in completion handler " + l03Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (vx0Var != null) {
                x(vx0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable o(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        wo2 wo2Var = (wo2) obj;
        Object v = wo2Var.v();
        if (v instanceof po2) {
            cancellationException = ((po2) v).c();
        } else if (v instanceof ux0) {
            cancellationException = ((ux0) v).a;
        } else {
            if (v instanceof hk2) {
                h12.o(v, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new jo2("Parent job is ".concat(L(v)), cancellationException, wo2Var) : cancellationException2;
    }

    public final Object p(po2 po2Var, Object obj) {
        po2 po2Var2;
        Throwable th;
        Throwable r;
        wo2 wo2Var;
        po2 po2Var3;
        ux0 ux0Var = obj instanceof ux0 ? (ux0) obj : null;
        Throwable th2 = ux0Var != null ? ux0Var.a : null;
        synchronized (po2Var) {
            try {
                po2Var.d();
                ArrayList f = po2Var.f(th2);
                r = r(po2Var, f);
                if (r != null) {
                    try {
                        if (f.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f.size()));
                            int size = f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != r && th3 != r && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    bn8.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        po2Var2 = po2Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                po2Var2 = po2Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ux0(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ak.a.compareAndSwapInt((ux0) obj, ux0.b, 0, 1);
        }
        G(obj);
        Object ik2Var = obj instanceof hk2 ? new ik2((hk2) obj) : obj;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = b;
            wo2Var = this;
            po2Var3 = po2Var;
            if (unsafe.compareAndSwapObject(wo2Var, j, po2Var3, ik2Var) || unsafe.getObjectVolatile(wo2Var, j) != po2Var3) {
                break;
            }
            this = wo2Var;
            po2Var = po2Var3;
        }
        wo2Var.n(po2Var3, obj);
        return obj;
    }

    @Override // t21
    public final t21 plus(t21 t21Var) {
        return v08.c(this, t21Var);
    }

    public final Object q() {
        Object v = v();
        if (v instanceof hk2) {
            le6.f("This job has not completed yet");
            return null;
        }
        if (v instanceof ux0) {
            throw ((ux0) v).a;
        }
        return zj7.a(v);
    }

    public final Throwable r(po2 po2Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (po2Var.d()) {
                return new jo2(l(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof og6) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof og6)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean s() {
        return true;
    }

    @Override // io2
    public final boolean start() {
        int K;
        do {
            K = K(v());
            if (K == 0) {
                return false;
            }
        } while (K != 1);
        return true;
    }

    public boolean t() {
        return this instanceof rx0;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ea1.a(this);
    }

    public final p14 u(hk2 hk2Var) {
        p14 b2 = hk2Var.b();
        if (b2 != null) {
            return b2;
        }
        if (hk2Var instanceof xo1) {
            return new p14();
        }
        if (hk2Var instanceof mo2) {
            J((mo2) hk2Var);
            return null;
        }
        h12.o(hk2Var, "State should have list: ");
        return null;
    }

    public final Object v() {
        return ak.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(io2 io2Var) {
        long j = a;
        q14 q14Var = q14.a;
        if (io2Var == null) {
            ak.a.putObjectVolatile(this, j, q14Var);
            return;
        }
        io2Var.start();
        us0 attachChild = io2Var.attachChild(this);
        Unsafe unsafe = ak.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (v() instanceof hk2) {
            return;
        }
        attachChild.dispose();
        unsafe.putObjectVolatile(this, j, q14Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:

        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ek1 z(boolean z, mo2 mo2Var) {
        wo2 wo2Var;
        mo2 mo2Var2;
        q14 q14Var;
        boolean c2;
        mo2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof xo1) {
                xo1 xo1Var = (xo1) v;
                if (xo1Var.a) {
                    while (true) {
                        Unsafe unsafe = ak.a;
                        long j = b;
                        wo2Var = this;
                        mo2Var2 = mo2Var;
                        if (unsafe.compareAndSwapObject(wo2Var, j, v, mo2Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(wo2Var, j) == v) {
                            this = wo2Var;
                            mo2Var = mo2Var2;
                        }
                    }
                } else {
                    wo2Var = this;
                    mo2Var2 = mo2Var;
                    wo2Var.I(xo1Var);
                }
                this = wo2Var;
                mo2Var = mo2Var2;
            } else {
                wo2Var = this;
                mo2Var2 = mo2Var;
                boolean z2 = v instanceof hk2;
                q14Var = q14.a;
                if (z2) {
                    hk2 hk2Var = (hk2) v;
                    p14 b2 = hk2Var.b();
                    if (b2 == null) {
                        wo2Var.J((mo2) v);
                    } else {
                        if (mo2Var2.k()) {
                            po2 po2Var = hk2Var instanceof po2 ? (po2) hk2Var : null;
                            Throwable c3 = po2Var != null ? po2Var.c() : null;
                            if (c3 == null) {
                                c2 = b2.c(mo2Var2, 5);
                            } else if (z) {
                                mo2Var2.l(c3);
                                return q14Var;
                            }
                        } else {
                            c2 = b2.c(mo2Var2, 1);
                        }
                        if (c2) {
                            break;
                        }
                    }
                    this = wo2Var;
                    mo2Var = mo2Var2;
                } else if (z) {
                    Object v2 = wo2Var.v();
                    ux0 ux0Var = v2 instanceof ux0 ? (ux0) v2 : null;
                    mo2Var2.l(ux0Var != null ? ux0Var.a : null);
                }
            }
        }
        return q14Var;
    }

    @Override // io2
    public final ek1 invokeOnCompletion(v32 v32Var) {
        return z(true, new pm2(v32Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(vx0 vx0Var) {
        throw vx0Var;
    }
}
