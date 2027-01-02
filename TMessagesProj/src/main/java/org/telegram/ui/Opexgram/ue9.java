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

public class ue9 implements ow7 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ue9.class.getName());
    public static final t69 f;
    public static final Object h;
    public volatile Object a;
    public volatile zl8 b;
    public volatile q99 c;

    static {
        t69 c69Var;
        Throwable th2;
        try {
            c69Var = new lw8(AtomicReferenceFieldUpdater.newUpdater(q99.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(q99.class, q99.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ue9.class, q99.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ue9.class, zl8.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ue9.class, Object.class, "a"));
            th2 = null;
        } catch (Throwable failure) {
            th2 = failure;
            c69Var = new c69();
        }
        f = c69Var;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ue9 ue9Var) {
        q99 q99Var;
        t69 t69Var;
        zl8 zl8Var;
        zl8 zl8Var2;
        zl8 zl8Var3;
        do {
            q99Var = ue9Var.c;
            t69Var = f;
        } while (!t69Var.e(ue9Var, q99Var, q99.c));
        while (true) {
            zl8Var = null;
            if (q99Var == null) {
                break;
            }
            Thread thread = q99Var.a;
            if (thread != null) {
                q99Var.a = null;
                LockSupport.unpark(thread);
            }
            q99Var = q99Var.b;
        }
        do {
            zl8Var2 = ue9Var.b;
        } while (!t69Var.c(ue9Var, zl8Var2, zl8.d));
        while (true) {
            zl8Var3 = zl8Var;
            zl8Var = zl8Var2;
            if (zl8Var == null) {
                break;
            }
            zl8Var2 = zl8Var.c;
            zl8Var.c = zl8Var3;
        }
        while (zl8Var3 != null) {
            Runnable runnable = zl8Var3.a;
            zl8 zl8Var4 = zl8Var3.c;
            f(runnable, zl8Var3.b);
            zl8Var3 = zl8Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", nv1.m("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        try {
        if (obj instanceof a38) {
            CancellationException cancellationException = ((a38) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof tf8) {
            throw new ExecutionException(((tf8) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ow7
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        zl8 zl8Var = this.b;
        zl8 zl8Var2 = zl8.d;
        if (zl8Var != zl8Var2) {
            zl8 zl8Var3 = new zl8(runnable, executor);
            do {
                zl8Var3.c = zl8Var;
                if (f.c(this, zl8Var, zl8Var3)) {
                    return;
                } else {
                    zl8Var = this.b;
                }
            } while (zl8Var != zl8Var2);
        }
        f(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String c() {
        if (this instanceof ScheduledFuture) {
            return yz4.i(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new a38(new CancellationException("Future.cancel() was called.")) : z ? a38.b : a38.c)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try { if (false) OpexgramThrow.declare(ExecutionException.class);
                try { if (false) OpexgramThrow.declare(InterruptedException.class);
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

    public final void g(q99 q99Var) {
        q99Var.a = null;
        while (true) {
            q99 q99Var2 = this.c;
            if (q99Var2 != q99.c) {
                q99 q99Var3 = null;
                while (q99Var2 != null) {
                    q99 q99Var4 = q99Var2.b;
                    if (q99Var2.a != null) {
                        q99Var3 = q99Var2;
                    } else if (q99Var3 != null) {
                        q99Var3.b = q99Var4;
                        if (q99Var3.a == null) {
                            break;
                        }
                    } else if (f.e(this, q99Var2, q99Var4)) {
                    }
                    q99Var2 = q99Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        try {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            q99 q99Var = this.c;
            q99 q99Var2 = q99.c;
            if (q99Var != q99Var2) {
                q99 q99Var3 = new q99();
                do {
                    t69 t69Var = f;
                    t69Var.a(q99Var3, q99Var);
                    if (t69Var.e(this, q99Var, q99Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(q99Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(q99Var3);
                    } else {
                        q99Var = this.c;
                    }
                } while (q99Var != q99Var2);
            }
            return h(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String ue9Var = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = true;
            if (convert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = yz4.i(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(x93.j(str, " for ", ue9Var));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof a38;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof a38) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = c();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(concat);
                sb.append("]");
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            q99 q99Var = this.c;
            q99 q99Var2 = q99.c;
            if (q99Var != q99Var2) {
                q99 q99Var3 = new q99();
                do {
                    t69 t69Var = f;
                    t69Var.a(q99Var3, q99Var);
                    if (t69Var.e(this, q99Var, q99Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(q99Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    q99Var = this.c;
                } while (q99Var != q99Var2);
            }
            return h(this.a);
        }
        throw new InterruptedException();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
