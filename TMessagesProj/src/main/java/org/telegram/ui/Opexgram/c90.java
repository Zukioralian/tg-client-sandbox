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
        try {
        Unsafe unsafe = ak.a;
        f = unsafe.objectFieldOffset(c90.class.getDeclaredField("_decisionAndIndex$volatile"));
        l = unsafe.objectFieldOffset(c90.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(c90.class.getDeclaredField("_parentHandle$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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

    public final void B(Object value, int mode, l42 onCancellation) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long stateOffset = l;
            Object state = unsafe.getObjectVolatile(current, stateOffset);
            if (!(state instanceof r14)) {
                if (state instanceof g90) {
                    g90 cancelled = (g90) state;
                    if (unsafe.compareAndSwapInt(cancelled, g90.c, 0, 1)) {
                        if (onCancellation != null) {
                            current.k(onCancellation, cancelled.a, value);
                        }
                        return;
                    }
                }
                h12.o(value, "Already resumed, but proposed with update ");
                return;
            }
            Object update = D((r14) state, value, mode, onCancellation);
            while (true) {
                Unsafe retryUnsafe = ak.a;
                c90 receiver = current;
                if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                    if (!receiver.w()) {
                        receiver.n();
                    }
                    receiver.o(mode);
                    return;
                }
                current = receiver;
                if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                    break;
                }
            }
        }
    }

    public final void C(w21 w21Var) {
        j21 j21Var = this.d;
        yj1 yj1Var = j21Var instanceof yj1 ? (yj1) j21Var : null;
        B(kr6.a, (yj1Var != null ? yj1Var.d : null) == w21Var ? 4 : this.c, null);
    }

    public final j01 E(Object value, l42 onCancellation) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long stateOffset = l;
            Object state = unsafe.getObjectVolatile(current, stateOffset);
            if (!(state instanceof r14)) {
                return null;
            }
            Object update = D((r14) state, value, current.c, onCancellation);
            while (true) {
                Unsafe retryUnsafe = ak.a;
                c90 receiver = current;
                if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                    boolean reusable = receiver.w();
                    j01 token = ve1.a;
                    if (!reusable) {
                        receiver.n();
                    }
                    return token;
                }
                current = receiver;
                if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                    break;
                }
            }
        }
    }

    @Override // e07
    public final void a(sm5 segment, int index) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long decisionOffset = f;
            int decision = unsafe.getIntVolatile(current, decisionOffset);
            if ((decision & 536870911) != 536870911) {
                le6.f("invokeOnCancellation should be called at most once");
                return;
            }
            c90 receiver = current;
            if (unsafe.compareAndSwapInt(receiver, decisionOffset, decision, ((decision >> 29) << 29) + index)) {
                receiver.v(segment);
                return;
            }
            current = receiver;
        }
    }

    @Override // a90
    public final j01 b(Object obj, l42 l42Var) {
        return E(obj, l42Var);
    }

    @Override // ak1
    public final void c(CancellationException cancellationException) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long stateOffset = l;
            Object state = unsafe.getObjectVolatile(current, stateOffset);
            if (state instanceof r14) {
                le6.f("Not completed");
                return;
            }
            if (state instanceof ux0) {
                return;
            }
            if (state instanceof sx0) {
                sx0 completed = (sx0) state;
                if (completed.e != null) {
                    le6.f("Must be called at most once");
                    return;
                }
                sx0 update = sx0.a(completed, null, cancellationException, 15);
                while (true) {
                    Unsafe retryUnsafe = ak.a;
                    c90 receiver = current;
                    if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                        y80 handler = completed.b;
                        if (handler != null) {
                            receiver.j(handler, cancellationException);
                        }
                        l42 onCancellation = completed.c;
                        if (onCancellation != null) {
                            receiver.k(onCancellation, cancellationException, completed.a);
                        }
                        return;
                    }
                    current = receiver;
                    if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                        break;
                    }
                }
            } else {
                sx0 update = new sx0(state, (y80) null, (l42) null, cancellationException, 14);
                while (true) {
                    Unsafe retryUnsafe = ak.a;
                    c90 receiver = current;
                    if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                        return;
                    }
                    current = receiver;
                    if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                        break;
                    }
                }
            }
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

    public final boolean m(Throwable cause) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long stateOffset = l;
            Object state = unsafe.getObjectVolatile(current, stateOffset);
            if (!(state instanceof r14)) {
                return false;
            }
            g90 cancelled = new g90(current, cause, state instanceof y80 || state instanceof sm5);
            while (true) {
                Unsafe retryUnsafe = ak.a;
                c90 receiver = current;
                if (retryUnsafe.compareAndSwapObject(receiver, l, state, cancelled)) {
                    if (state instanceof y80) {
                        receiver.j((y80) state, cause);
                    } else if (state instanceof sm5) {
                        receiver.l((sm5) state, cause);
                    }
                    if (!receiver.w()) {
                        receiver.n();
                    }
                    receiver.o(receiver.c);
                    return true;
                }
                current = receiver;
                if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                    break;
                }
            }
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

    public final void o(int mode) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long decisionOffset = f;
            int decision = unsafe.getIntVolatile(current, decisionOffset);
            int status = decision >> 29;
            if (status != 0) {
                if (status != 1) {
                    le6.f("Already resumed");
                    return;
                }
                boolean undispatched = mode == 4;
                j21 delegate = current.d;
                if (!undispatched && delegate instanceof yj1) {
                    boolean cancellableMode = mode == 1 || mode == 2;
                    int resumeMode = current.c;
                    if (cancellableMode == (resumeMode == 1 || resumeMode == 2)) {
                        yj1 dispatched = (yj1) delegate;
                        w21 dispatcher = dispatched.d;
                        t21 context = dispatched.e.getContext();
                        if (dispatcher.d(context)) {
                            dispatcher.c(context, current);
                            return;
                        }
                        dq1 eventLoop = rf6.a();
                        if (eventLoop.c >= 4294967296L) {
                            li queue = eventLoop.e;
                            if (queue == null) {
                                queue = new li();
                                eventLoop.e = queue;
                            }
                            queue.addLast(current);
                            return;
                        }
                        eventLoop.g(true);
                        try {
                            try {
                                tj8.a(current, delegate, true);
                                do {
                                } while (eventLoop.i());
                            } catch (Throwable error) {
                                current.h(error);
                            }
                        } finally {
                            eventLoop.f(true);
                        }
                        return;
                    }
                }
                tj8.a(current, delegate, undispatched);
                return;
            }
            c90 receiver = current;
            if (unsafe.compareAndSwapInt(receiver, decisionOffset, decision, 1073741824 + (decision & 536870911))) {
                return;
            }
            current = receiver;
        }
    }

    public Throwable p(wo2 wo2Var) {
        return wo2Var.getCancellationException();
    }

    public final Object q() {
        try {
        c90 current = this;
        boolean reusable = current.w();
        while (true) {
            Unsafe unsafe = ak.a;
            long decisionOffset = f;
            int decision = unsafe.getIntVolatile(current, decisionOffset);
            int status = decision >> 29;
            if (status != 0) {
                if (status != 2) {
                    le6.f("Already suspended");
                    return null;
                }
                if (reusable) {
                    current.z();
                }
                Object state = current.r();
                if (state instanceof ux0) {
                    throw ((ux0) state).a;
                }
                int mode = current.c;
                if (mode == 1 || mode == 2) {
                    io2 job = (io2) current.e.get(ke2.c);
                    if (job != null && !job.isActive()) {
                        CancellationException cancellation = job.getCancellationException();
                        current.c(cancellation);
                        throw cancellation;
                    }
                }
                return current.g(state);
            }
            c90 receiver = current;
            if (unsafe.compareAndSwapInt(receiver, decisionOffset, decision, 536870912 + (decision & 536870911))) {
                if ((ek1) unsafe.getObjectVolatile(receiver, h) == null) {
                    receiver.t();
                }
                if (reusable) {
                    receiver.z();
                }
                return c31.a;
            }
            current = receiver;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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
        c90 current = this;
        io2 job = (io2) current.e.get(ke2.c);
        if (job == null) {
            return null;
        }
        ek1 parentHandle = ns8.b(job, true, new ts0(current));
        while (true) {
            Unsafe unsafe = ak.a;
            long parentOffset = h;
            c90 receiver = current;
            if (unsafe.compareAndSwapObject(receiver, parentOffset, null, parentHandle)
                    || unsafe.getObjectVolatile(receiver, parentOffset) != null) {
                return parentHandle;
            }
            current = receiver;
        }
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

    public final void v(r14 handler) {
        c90 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long stateOffset = l;
            Object state = unsafe.getObjectVolatile(current, stateOffset);
            if (state instanceof x5) {
                while (true) {
                    Unsafe retryUnsafe = ak.a;
                    c90 receiver = current;
                    r14 registered = handler;
                    if (retryUnsafe.compareAndSwapObject(receiver, l, state, registered)) {
                        return;
                    }
                    current = receiver;
                    handler = registered;
                    if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                        break;
                    }
                }
            } else {
                if (state instanceof y80 || state instanceof sm5) {
                    x(handler, state);
                    throw null;
                }
                if (state instanceof ux0) {
                    ux0 completed = (ux0) state;
                    if (!unsafe.compareAndSwapInt(completed, ux0.b, 0, 1)) {
                        x(handler, state);
                        throw null;
                    }
                    if (state instanceof g90) {
                        Throwable cause = completed.a;
                        if (handler instanceof y80) {
                            current.j((y80) handler, cause);
                        } else {
                            current.l((sm5) handler, cause);
                        }
                    }
                    return;
                }
                if (state instanceof sx0) {
                    sx0 completed = (sx0) state;
                    if (completed.b != null) {
                        x(handler, state);
                        throw null;
                    }
                    if (handler instanceof sm5) {
                        return;
                    }
                    y80 cancellationHandler = (y80) handler;
                    Throwable cause = completed.e;
                    if (cause != null) {
                        current.j(cancellationHandler, cause);
                        return;
                    }
                    sx0 update = sx0.a(completed, cancellationHandler, null, 29);
                    while (true) {
                        Unsafe retryUnsafe = ak.a;
                        c90 receiver = current;
                        if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                            return;
                        }
                        current = receiver;
                        if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                            break;
                        }
                    }
                } else {
                    if (handler instanceof sm5) {
                        return;
                    }
                    sx0 update = new sx0(state, (y80) handler, (l42) null, (CancellationException) null, 28);
                    while (true) {
                        Unsafe retryUnsafe = ak.a;
                        c90 receiver = current;
                        if (retryUnsafe.compareAndSwapObject(receiver, l, state, update)) {
                            return;
                        }
                        current = receiver;
                        if (retryUnsafe.getObjectVolatile(receiver, stateOffset) != state) {
                            break;
                        }
                    }
                }
            }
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

    public final void z() {
        c90 current = this;
        j21 delegate = current.d;
        yj1 dispatched = delegate instanceof yj1 ? (yj1) delegate : null;
        if (dispatched == null) {
            return;
        }
        long reusableOffset = yj1.l;
        while (true) {
            Object state = ak.a.getObjectVolatile(dispatched, reusableOffset);
            j01 claimed = wi7.b;
            if (state == claimed) {
                while (true) {
                    Unsafe unsafe = ak.a;
                    c90 receiver = current;
                    if (unsafe.compareAndSwapObject(dispatched, yj1.l, claimed, receiver)) {
                        return;
                    }
                    current = receiver;
                    if (unsafe.getObjectVolatile(dispatched, reusableOffset) != claimed) {
                        break;
                    }
                }
            } else {
                if (!(state instanceof Throwable)) {
                    h12.o(state, "Inconsistent state ");
                    return;
                }
                while (true) {
                    Unsafe unsafe = ak.a;
                    if (unsafe.compareAndSwapObject(dispatched, yj1.l, state, null)) {
                        Throwable cause = (Throwable) state;
                        current.n();
                        current.m(cause);
                        return;
                    }
                    if (unsafe.getObjectVolatile(dispatched, reusableOffset) != state) {
                        bq2.j("Failed requirement.");
                        return;
                    }
                }
            }
        }
    }
}
