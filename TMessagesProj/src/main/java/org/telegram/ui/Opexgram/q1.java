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
        h1 h1Var = null;
        while (true) {
            for (p1 e2 = f.e(q1Var); e2 != null; e2 = e2.b) {
                Thread thread = e2.a;
                if (thread != null) {
                    e2.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            q1Var.d();
            h1 h1Var2 = h1Var;
            h1 d2 = f.d(q1Var);
            h1 h1Var3 = h1Var2;
            while (d2 != null) {
                h1 h1Var4 = d2.c;
                d2.c = h1Var3;
                h1Var3 = d2;
                d2 = h1Var4;
            }
            while (h1Var3 != null) {
                h1Var = h1Var3.c;
                Runnable runnable = h1Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof j1) {
                    j1 j1Var = (j1) runnable;
                    q1Var = j1Var.a;
                    if (q1Var.a == j1Var) {
                        if (f.b(q1Var, j1Var, i(j1Var.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = h1Var3.b;
                    Objects.requireNonNull(executor);
                    g(runnable, executor);
                }
                h1Var3 = h1Var;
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

    public static Object h(Object obj) {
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object i(hx2 hx2Var) {
        Object obj;
        Throwable th;
        if (hx2Var instanceof l1) {
            Object obj2 = ((q1) hx2Var).a;
            if (obj2 instanceof e1) {
                e1 e1Var = (e1) obj2;
                if (e1Var.a) {
                    obj2 = e1Var.b != null ? new e1(false, e1Var.b) : e1.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if (hx2Var instanceof q1) {
            q1 q1Var = (q1) hx2Var;
            if (q1Var instanceof l1) {
                Object obj3 = q1Var.a;
                if (obj3 instanceof g1) {
                    th = ((g1) obj3).a;
                    if (th != null) {
                        return new g1(th);
                    }
                }
            }
            th = null;
            if (th != null) {
            }
        }
        boolean isCancelled = hx2Var.isCancelled();
        boolean z = true;
        if ((!d) && isCancelled) {
            e1 e1Var2 = e1.d;
            Objects.requireNonNull(e1Var2);
            return e1Var2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = hx2Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error e2) {
                e = e2;
                return new g1(e);
            } catch (CancellationException e3) {
                if (isCancelled) {
                    return new e1(false, e3);
                }
                return new g1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + hx2Var, e3));
            } catch (ExecutionException e4) {
                if (!isCancelled) {
                    return new g1(e4.getCause());
                }
                return new e1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + hx2Var, e4));
            } catch (Exception e5) {
                e = e5;
                return new g1(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? h : obj;
        }
        return new e1(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + hx2Var));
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
        e1 e1Var;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof j1)) {
            return false;
        }
        if (d) {
            e1Var = new e1(z, new CancellationException("Future.cancel() was called."));
        } else {
            e1Var = z ? e1.c : e1.d;
            Objects.requireNonNull(e1Var);
        }
        boolean z2 = false;
        while (true) {
            if (f.b(this, obj, e1Var)) {
                f(this, z);
                if (!(obj instanceof j1)) {
                    break;
                }
                hx2 hx2Var = ((j1) obj).b;
                if (!(hx2Var instanceof l1)) {
                    hx2Var.cancel(z);
                    break;
                }
                this = (q1) hx2Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof j1)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (!(obj instanceof j1)) {
                    return z2;
                }
            }
        }
        return true;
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00c3 -> B:33:0x0083). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        long j2;
        long nanoTime;
        p1 p1Var = p1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof j1))) {
            return h(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            p1 p1Var2 = this.c;
            if (p1Var2 != p1Var) {
                p1 p1Var3 = new p1();
                z = true;
                while (true) {
                    tt7 tt7Var = f;
                    tt7Var.f(p1Var3, p1Var2);
                    j2 = j3;
                    if (!tt7Var.c(this, p1Var2, p1Var3)) {
                        p1Var2 = this.c;
                        if (p1Var2 == p1Var) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                k(p1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof j1))) {
                                return h(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                k(p1Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
                nanos = nanoTime;
                if (nanos <= j2) {
                    String q1Var = toString();
                    String obj3 = timeUnit.toString();
                    Locale locale = Locale.ROOT;
                    String lowerCase = obj3.toLowerCase(locale);
                    StringBuilder k = yz4.k(j, "Waited ", " ");
                    k.append(timeUnit.toString().toLowerCase(locale));
                    String sb = k.toString();
                    if (nanos + 1000 < j2) {
                        String concat = sb.concat(" (plus ");
                        long j4 = -nanos;
                        long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                        long nanos2 = j4 - timeUnit.toNanos(convert);
                        boolean z2 = (convert == j2 || nanos2 > 1000) ? z : false;
                        if (convert > j2) {
                            String str = concat + convert + " " + lowerCase;
                            if (z2) {
                                str = str.concat(",");
                            }
                            concat = str.concat(" ");
                        }
                        if (z2) {
                            concat = yz4.i(nanos2, concat, " nanoseconds ");
                        }
                        sb = concat.concat("delay)");
                    }
                    if (isDone()) {
                        throw new TimeoutException(sb.concat(" but future completed as timeout expired"));
                    }
                    throw new TimeoutException(x93.j(sb, " for ", q1Var));
                }
                Object obj4 = this.a;
                if ((obj4 != null ? z : false) && (!(obj4 instanceof j1))) {
                    return h(obj4);
                }
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
                nanoTime = nanoTime2 - System.nanoTime();
                nanos = nanoTime;
                if (nanos <= j2) {
                }
            }
            Object obj5 = this.a;
            Objects.requireNonNull(obj5);
            return h(obj5);
        }
        z = true;
        j2 = 0;
        if (nanos <= j2) {
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof e1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.a != null) & (!(r2 instanceof j1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(p1 p1Var) {
        p1Var.a = null;
        while (true) {
            p1 p1Var2 = this.c;
            if (p1Var2 != p1.c) {
                p1 p1Var3 = null;
                while (p1Var2 != null) {
                    p1 p1Var4 = p1Var2.b;
                    if (p1Var2.a != null) {
                        p1Var3 = p1Var2;
                    } else if (p1Var3 != null) {
                        p1Var3.b = p1Var4;
                        if (p1Var3.a == null) {
                            break;
                        }
                    } else if (f.c(this, p1Var2, p1Var4)) {
                    }
                    p1Var2 = p1Var4;
                }
                return;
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

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:

        if (r3.isEmpty() != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
                    if (str != null) {
                    }
                    str = null;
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
    public final Object get() {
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
