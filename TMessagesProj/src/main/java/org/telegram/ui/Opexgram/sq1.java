package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class sq1 extends rq1 implements xe1 {
    public final Executor c;

    public sq1(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // xe1
    public final ek1 a(long j, pg6 pg6Var, t21 t21Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(pg6Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                io2 io2Var = (io2) t21Var.get(ke2.c);
                if (io2Var != null) {
                    io2Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new dk1(scheduledFuture) : zb1.r.a(j, pg6Var, t21Var);
    }

    @Override // xe1
    public final void b(long j, c90 c90Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            gv7 gv7Var = new gv7(this, c90Var, (byte) 9);
            t21 t21Var = c90Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(gv7Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                io2 io2Var = (io2) t21Var.get(ke2.c);
                if (io2Var != null) {
                    io2Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            c90Var.v(new x80(scheduledFuture, (byte) 0));
        } else {
            zb1.r.b(j, c90Var);
        }
    }

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            io2 io2Var = (io2) t21Var.get(ke2.c);
            if (io2Var != null) {
                io2Var.cancel(cancellationException);
            }
            pd1 pd1Var = bk1.a;
            pc1.c.c(t21Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sq1) && ((sq1) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // w21
    public final String toString() {
        return this.c.toString();
    }
}
