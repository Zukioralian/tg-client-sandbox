package org.telegram.ui.Opexgram;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class mw3 extends fo8 implements ScheduledFuture, hx2, Future {
    public final q1 b;
    public final ScheduledFuture c;

    public mw3(q1 q1Var, ScheduledFuture scheduledFuture) {
        this.b = q1Var;
        this.c = scheduledFuture;
    }

    @Override // hx2
    public final void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    @Override // fo8
    public final Object c() {
        return this.b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean d = d(z);
        if (d) {
            this.c.cancel(z);
        }
        return d;
    }

    public final int compareTo(Delayed delayed) {
        return this.c.compareTo(delayed);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return compareTo((Delayed) obj);
    }

    public final boolean d(boolean z) {
        return this.b.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
        return this.b.get();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.c.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        try {
        return this.b.get(j, timeUnit);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
