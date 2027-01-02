package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

public final class ky7 extends ot7 implements ow7 {
    public ow7 l;
    public ScheduledFuture n;

    public static Object e(Object obj) {
        try {
        if (obj instanceof ws7) {
            RuntimeException runtimeException = ((ws7) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof zs7)) {
            if (obj == ot7.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((zs7) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        ot7.e.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(zs7.c.a);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static boolean g(Object obj) {
        return !(obj instanceof xs7);
    }

    public static Object h(ow7 ow7Var) {
        Throwable e = null;
        Object obj;
        Throwable d;
        if (ow7Var instanceof ky7) {
            Object obj2 = ((ky7) ow7Var).a;
            if (obj2 instanceof ws7) {
                ws7 ws7Var = (ws7) obj2;
                if (ws7Var.a) {
                    RuntimeException runtimeException = ws7Var.b;
                    obj2 = runtimeException != null ? new ws7(false, runtimeException) : ws7.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((ow7Var instanceof ot7) && (d = ((ot7) ow7Var).d()) != null) {
            return new zs7(d);
        }
        boolean isCancelled = ow7Var.isCancelled();
        boolean z = true;
        if ((!ot7.f) && isCancelled) {
            ws7 ws7Var2 = ws7.d;
            Objects.requireNonNull(ws7Var2);
            return ws7Var2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = ow7Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e$1) {
                e = e$1;
                return new zs7(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new zs7(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(ow7Var)), e2)) : new ws7(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ws7(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ow7Var)), e3)) : new zs7(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new zs7(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ws7(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ow7Var)))) : obj == null ? ot7.d : obj;
    }

    public static void j(ky7 ky7Var) {
        at7 at7Var;
        at7 at7Var2 = null;
        outer:
        while (true) {
            ky7Var.getClass();
            for (it7 b = ot7.h.b(ky7Var); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            ow7 ow7Var = ky7Var.l;
            if ((ow7Var != null) & (ky7Var.a instanceof ws7)) {
                Object obj = ky7Var.a;
                ow7Var.cancel((obj instanceof ws7) && ((ws7) obj).a);
            }
            ScheduledFuture scheduledFuture = ky7Var.n;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ky7Var.l = null;
            ky7Var.n = null;
            at7 at7Var3 = at7Var2;
            at7 a = ot7.h.a(ky7Var);
            at7 at7Var4 = at7Var3;
            while (a != null) {
                at7 at7Var5 = a.c;
                a.c = at7Var4;
                at7Var4 = a;
                a = at7Var5;
            }
            while (at7Var4 != null) {
                Runnable runnable = at7Var4.a;
                at7Var = at7Var4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof xs7) {
                    xs7 xs7Var = (xs7) runnable;
                    ky7Var = xs7Var.a;
                    if (ky7Var.a == xs7Var) {
                        if (ot7.h.f(ky7Var, xs7Var, h(xs7Var.b))) {
                            at7Var2 = at7Var;
                            continue outer;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = at7Var4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                at7Var4 = at7Var;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            ot7.e.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nv1.m("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // ow7
    public final void b(Runnable runnable, Executor executor) {
        at7 at7Var;
        at7 at7Var2 = at7.d;
        if (executor == null) {
            f67.j("Executor was null.");
            return;
        }
        if (!isDone() && (at7Var = this.b) != at7Var2) {
            at7 at7Var3 = new at7(runnable, executor);
            do {
                at7Var3.c = at7Var;
                if (ot7.h.e(this, at7Var, at7Var3)) {
                    return;
                } else {
                    at7Var = this.b;
                }
            } while (at7Var != at7Var2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ws7 ws7Var;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof xs7)) {
            return false;
        }
        if (ot7.f) {
            ws7Var = new ws7(z, new CancellationException("Future.cancel() was called."));
        } else {
            ws7Var = z ? ws7.c : ws7.d;
            Objects.requireNonNull(ws7Var);
        }
        boolean z2 = false;
        ky7 cur = this;
        while (true) {
            if (ot7.h.f(cur, obj, ws7Var)) {
                j(cur);
                if (!(obj instanceof xs7)) {
                    break;
                }
                ow7 ow7Var = ((xs7) obj).b;
                if (!(ow7Var instanceof ky7)) {
                    ow7Var.cancel(z);
                    break;
                }
                cur = (ky7) ow7Var;
                obj = cur.a;
                if (!(obj == null) && !(obj instanceof xs7)) {
                    break;
                }
                z2 = true;
            } else {
                obj = cur.a;
                if (g(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // ot7
    public final Throwable d() {
        if (!(this instanceof ky7)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof zs7) {
            return ((zs7) obj).a;
        }
        return null;
    }

    public final String f() {
        ow7 ow7Var = this.l;
        ScheduledFuture scheduledFuture = this.n;
        if (ow7Var == null) {
            return null;
        }
        String j = x93.j("inputFuture=[", ow7Var.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return j + ", remaining delay=[" + delay + " ms]";
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00bd -> B:33:0x0080). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        try {
        long j2;
        long nanoTime;
        it7 it7Var = it7.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            it7 it7Var2 = this.c;
            if (it7Var2 != it7Var) {
                it7 it7Var3 = new it7();
                while (true) {
                    s59 s59Var = ot7.h;
                    s59Var.c(it7Var3, it7Var2);
                    j2 = j3;
                    if (!s59Var.g(this, it7Var2, it7Var3)) {
                        it7Var2 = this.c;
                        if (it7Var2 == it7Var) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(it7Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                c(it7Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String ky7Var = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = convert == j2 || nanos2 > 1000;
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
            throw new TimeoutException(x93.j(str, " for ", ky7Var));
        }
        Object obj5 = this.a;
        if ((obj5 != null) && g(obj5)) {
            return e(obj5);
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

    public final void i(StringBuilder sb) {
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof ws7;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & g(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:

        if (r3.isEmpty() != false) goto L32;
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
        if (this.a instanceof ws7) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof xs7) {
                sb.append(", setFuture=[");
                ow7 ow7Var = ((xs7) obj).b;
                try {
                    if (ow7Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ow7Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    concat = f();
                    if (concat != null) {
                    }
                    concat = null;
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (concat != null) {
                    sb.append(", info=[");
                    sb.append(concat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
        Object obj;
        it7 it7Var = it7.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            it7 it7Var2 = this.c;
            if (it7Var2 != it7Var) {
                it7 it7Var3 = new it7();
                do {
                    s59 s59Var = ot7.h;
                    s59Var.c(it7Var3, it7Var2);
                    if (s59Var.g(this, it7Var2, it7Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                c(it7Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    it7Var2 = this.c;
                } while (it7Var2 != it7Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
