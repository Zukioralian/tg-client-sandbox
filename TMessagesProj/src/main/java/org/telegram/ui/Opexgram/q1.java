package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class q1 implements hx2 {
    public static final boolean d;
    public static final vt2 e;
    public static final tt7 f;
    public static final Object h;
    public volatile Object a;
    public volatile h1 b;
    public volatile p1 c;

    static {
        boolean z;
        Throwable th;
        tt7 k1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = new vt2(q1.class, (byte) 0);
        Throwable th2 = null;
        try {
            k1Var = new o1();
            th = null;
        } catch (Error | Exception e2) {
            th = e2;
            try {
                k1Var = new i1(AtomicReferenceFieldUpdater.newUpdater(p1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(p1.class, p1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q1.class, p1.class, "c"), AtomicReferenceFieldUpdater.newUpdater(q1.class, h1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q1.class, Object.class, "a"));
            } catch (Error | Exception e3) {
                th2 = e3;
                k1Var = new k1();
            }
        }
        f = k1Var;
        if (th2 != null) {
            vt2 vt2Var = e;
            Logger a = vt2Var.a();
            Level level = Level.SEVERE;
            a.log(level, "UnsafeAtomicHelper is broken!", th);
            vt2Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void f(q1 q1Var, boolean z) {
        h1 remaining = null;
        completion: while (true) {
            for (p1 waiter = f.e(q1Var); waiter != null; waiter = waiter.b) {
                Thread thread = waiter.a;
                if (thread != null) {
                    waiter.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            q1Var.d();
            h1 listeners = f.d(q1Var);
            while (listeners != null) {
                h1 next = listeners.c;
                listeners.c = remaining;
                remaining = listeners;
                listeners = next;
            }
            while (remaining != null) {
                h1 listener = remaining;
                remaining = listener.c;
                Runnable runnable = listener.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof j1) {
                    j1 link = (j1) runnable;
                    q1 owner = link.a;
                    if (owner.a == link && f.b(owner, link, i(link.b))) {
                        q1Var = owner;
                        continue completion;
                    }
                } else {
                    Executor executor = listener.b;
                    Objects.requireNonNull(executor);
                    g(runnable, executor);
                }
            }
            return;
        }
    }

    public static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object h(Object obj) throws ExecutionException {
        if (obj instanceof e1) {
            RuntimeException runtimeException = ((e1) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof g1) {
            throw new ExecutionException(((g1) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object i(hx2 hx2Var) {
        if (hx2Var instanceof l1) {
            Object state = ((q1) hx2Var).a;
            if (state instanceof e1) {
                e1 cancellation = (e1) state;
                if (cancellation.a) {
                    state = cancellation.b != null ? new e1(false, cancellation.b) : e1.d;
                }
            }
            Objects.requireNonNull(state);
            return state;
        }
        boolean cancelled = hx2Var.isCancelled();
        if (!d && cancelled) {
            e1 cancellation = e1.d;
            Objects.requireNonNull(cancellation);
            return cancellation;
        }
        try {
            Object result;
            boolean interrupted = false;
            try {
                while (true) {
                    try {
                        result = hx2Var.get();
                        break;
                    } catch (InterruptedException ignored) {
                        interrupted = true;
                    }
                }
            } finally {
                if (interrupted) {
                    Thread.currentThread().interrupt();
                }
            }
            if (cancelled) {
                return new e1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + hx2Var));
            }
            return result == null ? h : result;
        } catch (ExecutionException exception) {
            if (cancelled) {
                return new e1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + hx2Var, exception));
            }
            return new g1(exception.getCause());
        } catch (CancellationException exception) {
            if (cancelled) {
                return new e1(false, exception);
            }
            return new g1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + hx2Var, exception));
        } catch (Exception | Error exception) {
            return new g1(exception);
        }
    }

    @Override // hx2
    public final void a(Runnable runnable, Executor executor) {
        h1 h1Var;
        h1 h1Var2 = h1.d;
        if (!isDone() && (h1Var = this.b) != h1Var2) {
            h1 h1Var3 = new h1(runnable, executor);
            do {
                h1Var3.c = h1Var;
                if (f.a(this, h1Var, h1Var3)) {
                    return;
                } else {
                    h1Var = this.b;
                }
            } while (h1Var != h1Var2);
        }
        g(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            } catch (Exception e3) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e3.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        e(sb, obj);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        q1 future = this;
        Object state = future.a;
        if (state != null && !(state instanceof j1)) {
            return false;
        }
        e1 cancellation;
        if (d) {
            cancellation = new e1(z, new CancellationException("Future.cancel() was called."));
        } else {
            cancellation = z ? e1.c : e1.d;
            Objects.requireNonNull(cancellation);
        }
        boolean cancelled = false;
        while (true) {
            if (f.b(future, state, cancellation)) {
                f(future, z);
                if (!(state instanceof j1)) {
                    return true;
                }
                hx2 delegate = ((j1) state).b;
                if (!(delegate instanceof l1)) {
                    delegate.cancel(z);
                    return true;
                }
                future = (q1) delegate;
                state = future.a;
                if (state != null && !(state instanceof j1)) {
                    return true;
                }
                cancelled = true;
            } else {
                state = future.a;
                if (!(state instanceof j1)) {
                    return cancelled;
                }
            }
        }
    }

    public final void e(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object state = this.a;
        if (state != null && !(state instanceof j1)) {
            return h(state);
        }
        long deadline = nanos > 0 ? System.nanoTime() + nanos : 0L;
        waitWithParking: if (nanos >= 1000L) {
            p1 head = this.c;
            if (head != p1.c) {
                p1 waiter = new p1();
                do {
                    tt7 atomic = f;
                    atomic.f(waiter, head);
                    if (atomic.c(this, head, waiter)) {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                k(waiter);
                                throw new InterruptedException();
                            }
                            state = this.a;
                            if (state != null && !(state instanceof j1)) {
                                return h(state);
                            }
                            nanos = deadline - System.nanoTime();
                            if (nanos < 1000L) {
                                k(waiter);
                                break waitWithParking;
                            }
                        }
                    }
                    head = this.c;
                } while (head != p1.c);
            }
            state = this.a;
            Objects.requireNonNull(state);
            return h(state);
        }
        while (nanos > 0L) {
            state = this.a;
            if (state != null && !(state instanceof j1)) {
                return h(state);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = deadline - System.nanoTime();
        }
        String futureString = toString();
        String unitString = unit.toString().toLowerCase(Locale.ROOT);
        String message = "Waited " + timeout + " " + unitString;
        if (nanos + 1000L < 0L) {
            message += " (plus ";
            long overWaitNanos = -nanos;
            long overWaitUnits = unit.convert(overWaitNanos, TimeUnit.NANOSECONDS);
            long leftoverNanos = overWaitNanos - unit.toNanos(overWaitUnits);
            boolean showNanos = overWaitUnits == 0L || leftoverNanos > 1000L;
            if (overWaitUnits > 0L) {
                message += overWaitUnits + " " + unitString;
                if (showNanos) {
                    message += ",";
                }
                message += " ";
            }
            if (showNanos) {
                message += leftoverNanos + " nanoseconds ";
            }
            message += "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(message + " but future completed as timeout expired");
        }
        throw new TimeoutException(message + " for " + futureString);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof e1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object state = this.a;
        return (state != null) & !(state instanceof j1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(p1 waiter) {
        waiter.a = null;
        restart: while (true) {
            p1 current = this.c;
            if (current == p1.c) {
                return;
            }
            p1 previous = null;
            while (current != null) {
                p1 next = current.b;
                if (current.a != null) {
                    previous = current;
                } else if (previous != null) {
                    previous.b = next;
                    if (previous.a == null) {
                        continue restart;
                    }
                } else if (!f.c(this, current, next)) {
                    continue restart;
                }
                current = next;
            }
            return;
        }
    }

    public final boolean l(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (!f.b(this, null, obj)) {
            return false;
        }
        f(this, false);
        return true;
    }

    public final boolean m(Throwable th) {
        th.getClass();
        if (!f.b(this, null, new g1(th))) {
            return false;
        }
        f(this, false);
        return true;
    }

    public final boolean n(hx2 hx2Var) {
        g1 g1Var;
        hx2Var.getClass();
        Object obj = this.a;
        if (obj == null) {
            if (hx2Var.isDone()) {
                if (f.b(this, null, i(hx2Var))) {
                    f(this, false);
                    return true;
                }
                return false;
            }
            j1 j1Var = new j1(this, hx2Var);
            if (f.b(this, null, j1Var)) {
                try {
                    hx2Var.a(j1Var, uj1.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        g1Var = new g1(th);
                    } catch (Error | Exception unused) {
                        g1Var = g1.b;
                    }
                    f.b(this, j1Var, g1Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof e1) {
            hx2Var.cancel(((e1) obj).a);
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof j1) {
                sb.append(", setFuture=[");
                hx2 hx2Var = ((j1) obj).b;
                try {
                    if (hx2Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(hx2Var);
                    }
                } catch (Exception | StackOverflowError e2) {
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e2.getClass());
                }
                sb.append("]");
            } else {
                try {
                    str = j();
                    if (str == null || str.isEmpty()) {
                        str = null;
                    }
                } catch (Exception | StackOverflowError e3) {
                    str = "Exception thrown from implementation: " + e3.getClass();
                }
                if (str != null) {
                    sb.append(", info=[");
                    sb.append(str);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                c(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        Object obj;
        p1 p1Var = p1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof j1))) {
                return h(obj2);
            }
            p1 p1Var2 = this.c;
            if (p1Var2 != p1Var) {
                p1 p1Var3 = new p1();
                do {
                    tt7 tt7Var = f;
                    tt7Var.f(p1Var3, p1Var2);
                    if (tt7Var.c(this, p1Var2, p1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                k(p1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof j1))));
                        return h(obj);
                    }
                    p1Var2 = this.c;
                } while (p1Var2 != p1Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return h(obj3);
        }
        throw new InterruptedException();
    }
}
