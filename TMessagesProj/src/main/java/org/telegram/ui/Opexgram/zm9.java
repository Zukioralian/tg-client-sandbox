package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class zm9 extends jm9 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public zm9(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // jm9, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        w1.i(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        dn9 dn9Var = new dn9(Executors.callable(runnable, null));
        return new lm9(dn9Var, this.b.schedule(dn9Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ym9 ym9Var = new ym9(runnable);
        return new lm9(ym9Var, this.b.scheduleAtFixedRate(ym9Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ym9 ym9Var = new ym9(runnable);
        return new lm9(ym9Var, this.b.scheduleWithFixedDelay(ym9Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        dn9 dn9Var = new dn9(callable);
        return new lm9(dn9Var, this.b.schedule(dn9Var, j, timeUnit));
    }
}
