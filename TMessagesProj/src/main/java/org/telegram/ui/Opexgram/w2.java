package org.telegram.ui.Opexgram;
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

public abstract class w2 implements hx2 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(w2.class.getName());
    public static final eu7 f;
    public static final Object h;
    public volatile Object a;
    public volatile r2 b;
    public volatile v2 c;

    static {
        eu7 u2Var;
        try {
            u2Var = new s2(AtomicReferenceFieldUpdater.newUpdater(v2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(v2.class, v2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(w2.class, v2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(w2.class, r2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(w2.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            u2Var = new u2();
        }
        f = u2Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void e(w2 w2Var) {
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3 = null;
        while (true) {
            v2 v2Var = w2Var.c;
            if (f.c(w2Var, v2Var, v2.c)) {
                while (v2Var != null) {
                    Thread thread = v2Var.a;
                    if (thread != null) {
                        v2Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    v2Var = v2Var.b;
                }
                w2Var.d();
                do {
                    r2Var = w2Var.b;
                } while (!f.a(w2Var, r2Var, r2.d));
                while (true) {
                    r2Var2 = r2Var3;
                    r2Var3 = r2Var;
                    if (r2Var3 == null) {
                        break;
                    }
                    r2Var = r2Var3.c;
                    r2Var3.c = r2Var2;
                }
                while (r2Var2 != null) {
                    r2Var3 = r2Var2.c;
                    Runnable runnable = r2Var2.a;
                    if (runnable instanceof t2) {
                        t2 t2Var = (t2) runnable;
                        w2Var = t2Var.a;
                        if (w2Var.a == t2Var) {
                            if (f.b(w2Var, t2Var, h(t2Var.b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        f(runnable, r2Var2.b);
                    }
                    r2Var2 = r2Var3;
                }
                return;
            }
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) {
        if (obj instanceof p2) {
            CancellationException cancellationException = ((p2) obj).b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof q2) {
            throw new ExecutionException(((q2) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object h(hx2 hx2Var) {
        Object obj;
        if (hx2Var instanceof w2) {
            Object obj2 = ((w2) hx2Var).a;
            if (!(obj2 instanceof p2)) {
                return obj2;
            }
            p2 p2Var = (p2) obj2;
            return p2Var.a ? p2Var.b != null ? new p2(false, p2Var.b) : p2.d : obj2;
        }
        boolean isCancelled = hx2Var.isCancelled();
        boolean z = true;
        if ((!d) && isCancelled) {
            return p2.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = hx2Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e2) {
                if (isCancelled) {
                    return new p2(false, e2);
                }
                return new q2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + hx2Var, e2));
            } catch (ExecutionException e3) {
                return new q2(e3.getCause());
            } catch (Throwable th2) {
                return new q2(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? h : obj;
    }

    @Override // hx2
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        r2 r2Var = this.b;
        r2 r2Var2 = r2.d;
        if (r2Var != r2Var2) {
            r2 r2Var3 = new r2(runnable, executor);
            do {
                r2Var3.c = r2Var;
                if (f.a(this, r2Var, r2Var3)) {
                    return;
                } else {
                    r2Var = this.b;
                }
            } while (r2Var != r2Var2);
        }
        f(runnable, executor);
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
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof t2)) {
            return false;
        }
        p2 p2Var = d ? new p2(z, new CancellationException("Future.cancel() was called.")) : z ? p2.c : p2.d;
        boolean z2 = false;
        while (true) {
            if (f.b(this, obj, p2Var)) {
                e(this);
                if (!(obj instanceof t2)) {
                    break;
                }
                hx2 hx2Var = ((t2) obj).b;
                if (!(hx2Var instanceof w2)) {
                    hx2Var.cancel(z);
                    break;
                }
                this = (w2) hx2Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof t2)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (!(obj instanceof t2)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b0 -> B:33:0x0078). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        long nanoTime;
        v2 v2Var = v2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof t2))) {
            return g(obj);
        }
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            v2 v2Var2 = this.c;
            if (v2Var2 != v2Var) {
                v2 v2Var3 = new v2();
                z = true;
                do {
                    eu7 eu7Var = f;
                    eu7Var.d(v2Var3, v2Var2);
                    if (eu7Var.c(this, v2Var2, v2Var3)) {
                        while (true) {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(v2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof t2))) {
                                return g(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                j(v2Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    } else {
                        v2Var2 = this.c;
                    }
                } while (v2Var2 != v2Var);
            }
            return g(this.a);
        }
        z = true;
        if (nanos <= 0) {
            String w2Var = toString();
            String obj3 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj3.toLowerCase(locale);
            StringBuilder k = yz4.k(j, "Waited ", " ");
            k.append(timeUnit.toString().toLowerCase(locale));
            String sb = k.toString();
            if (nanos + 1000 < 0) {
                String concat = sb.concat(" (plus ");
                long j2 = -nanos;
                long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(convert);
                boolean z2 = (convert == 0 || nanos2 > 1000) ? z : false;
                if (convert > 0) {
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
            throw new TimeoutException(x93.j(sb, " for ", w2Var));
        }
        Object obj4 = this.a;
        if ((obj4 != null ? z : false) && (!(obj4 instanceof t2))) {
            return g(obj4);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        Object obj = this.a;
        if (obj instanceof t2) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            hx2 hx2Var = ((t2) obj).b;
            return w80.m(sb, hx2Var == this ? "this future" : String.valueOf(hx2Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof p2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.a != null) & (!(r2 instanceof t2));
    }

    public final void j(v2 v2Var) {
        v2Var.a = null;
        while (true) {
            v2 v2Var2 = this.c;
            if (v2Var2 != v2.c) {
                v2 v2Var3 = null;
                while (v2Var2 != null) {
                    v2 v2Var4 = v2Var2.b;
                    if (v2Var2.a != null) {
                        v2Var3 = v2Var2;
                    } else if (v2Var3 != null) {
                        v2Var3.b = v2Var4;
                        if (v2Var3.a == null) {
                            break;
                        }
                    } else if (f.c(this, v2Var2, v2Var4)) {
                    }
                    v2Var2 = v2Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean k(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (!f.b(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public final boolean l(Throwable th) {
        if (!f.b(this, null, new q2(th))) {
            return false;
        }
        e(this);
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof p2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                str = i();
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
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
        v2 v2Var = v2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof t2))) {
                return g(obj2);
            }
            v2 v2Var2 = this.c;
            if (v2Var2 != v2Var) {
                v2 v2Var3 = new v2();
                do {
                    eu7 eu7Var = f;
                    eu7Var.d(v2Var3, v2Var2);
                    if (eu7Var.c(this, v2Var2, v2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                j(v2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof t2))));
                        return g(obj);
                    }
                    v2Var2 = this.c;
                } while (v2Var2 != v2Var);
            }
            return g(this.a);
        }
        throw new InterruptedException();
    }
}
