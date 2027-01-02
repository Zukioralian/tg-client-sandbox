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

public abstract class rl9 implements hx2 {
    public static final boolean d;
    public static final Logger e;
    public static final ba9 f;
    public static final Object h;
    public volatile Object a;
    public volatile ll9 b;
    public volatile pl9 c;

    static {
        boolean z;
        ba9 nl9Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(rl9.class.getName());
        try {
            nl9Var = new ol9();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                nl9Var = new ml9(AtomicReferenceFieldUpdater.newUpdater(pl9.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(pl9.class, pl9.class, "b"), AtomicReferenceFieldUpdater.newUpdater(rl9.class, pl9.class, "c"), AtomicReferenceFieldUpdater.newUpdater(rl9.class, ll9.class, "b"), AtomicReferenceFieldUpdater.newUpdater(rl9.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                nl9Var = new nl9();
                th = e3;
                th2 = e2;
            }
        }
        f = nl9Var;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(rl9 rl9Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try { if (false) OpexgramThrow.declare(InterruptedException.class);
                obj = rl9Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(rl9 rl9Var) {
        for (pl9 b = f.b(rl9Var); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        rl9Var.d();
        ll9 a = f.a(rl9Var);
        ll9 ll9Var = null;
        while (a != null) {
            ll9 ll9Var2 = a.c;
            a.c = ll9Var;
            ll9Var = a;
            a = ll9Var2;
        }
        while (ll9Var != null) {
            Runnable runnable = ll9Var.a;
            ll9 ll9Var3 = ll9Var.c;
            runnable.getClass();
            Executor executor = ll9Var.b;
            executor.getClass();
            h(runnable, executor);
            ll9Var = ll9Var3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nv1.m("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        try {
        if (obj instanceof jl9) {
            RuntimeException runtimeException = ((jl9) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof kl9) {
            throw new ExecutionException(((kl9) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // hx2
    public final void a(Runnable runnable, Executor executor) {
        ll9 ll9Var;
        ll9 ll9Var2 = ll9.d;
        if (!isDone() && (ll9Var = this.b) != ll9Var2) {
            ll9 ll9Var3 = new ll9(runnable, executor);
            do {
                ll9Var3.c = ll9Var;
                if (f.e(this, ll9Var, ll9Var3)) {
                    return;
                } else {
                    ll9Var = this.b;
                }
            } while (ll9Var != ll9Var2);
        }
        h(runnable, executor);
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
        jl9 jl9Var;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            jl9Var = new jl9(z, new CancellationException("Future.cancel() was called."));
        } else {
            jl9Var = z ? jl9.c : jl9.d;
            jl9Var.getClass();
        }
        if (!f.f(this, obj, jl9Var)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void f(StringBuilder sb) {
        try { if (false) OpexgramThrow.declare(ExecutionException.class);
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:27:0x006b). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        try {
        long j2;
        long nanoTime;
        pl9 pl9Var = pl9.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return j(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            pl9 pl9Var2 = this.c;
            if (pl9Var2 != pl9Var) {
                pl9 pl9Var3 = new pl9();
                while (true) {
                    ba9 ba9Var = f;
                    ba9Var.c(pl9Var3, pl9Var2);
                    boolean g = ba9Var.g(this, pl9Var2, pl9Var3);
                    j2 = j3;
                    if (!g) {
                        pl9Var2 = this.c;
                        if (pl9Var2 == pl9Var) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(pl9Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(pl9Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String rl9Var = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = true;
                if (convert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (convert > j2) {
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
            throw new TimeoutException(x93.j(str, " for ", rl9Var));
        }
        Object obj5 = this.a;
        if (obj5 != null) {
            return j(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void i(pl9 pl9Var) {
        pl9Var.a = null;
        while (true) {
            pl9 pl9Var2 = this.c;
            if (pl9Var2 != pl9.c) {
                pl9 pl9Var3 = null;
                while (pl9Var2 != null) {
                    pl9 pl9Var4 = pl9Var2.b;
                    if (pl9Var2.a != null) {
                        pl9Var3 = pl9Var2;
                    } else if (pl9Var3 != null) {
                        pl9Var3.b = pl9Var4;
                        if (pl9Var3.a == null) {
                            break;
                        }
                    } else if (f.g(this, pl9Var2, pl9Var4)) {
                    }
                    pl9Var2 = pl9Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof jl9;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:

        if (r3.isEmpty() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof jl9) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = c();
                int i = c88.a;
                if (concat == null || concat.isEmpty()) {
                    concat = null;
                }
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                sb.append(", info=[");
                sb.append(concat);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
        Object obj;
        pl9 pl9Var = pl9.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            pl9 pl9Var2 = this.c;
            if (pl9Var2 != pl9Var) {
                pl9 pl9Var3 = new pl9();
                do {
                    ba9 ba9Var = f;
                    ba9Var.c(pl9Var3, pl9Var2);
                    if (ba9Var.g(this, pl9Var2, pl9Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(pl9Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    pl9Var2 = this.c;
                } while (pl9Var2 != pl9Var);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
