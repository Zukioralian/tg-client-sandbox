package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class ow3 extends lw3 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public ow3(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // lw3, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        w1.f(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        yn6 yn6Var = new yn6(Executors.callable(runnable, null));
        return new mw3(yn6Var, this.b.schedule(yn6Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nw3 nw3Var = new nw3(runnable);
        return new mw3(nw3Var, this.b.scheduleAtFixedRate(nw3Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        nw3 nw3Var = new nw3(runnable);
        return new mw3(nw3Var, this.b.scheduleWithFixedDelay(nw3Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        yn6 yn6Var = new yn6(callable);
        return new mw3(yn6Var, this.b.schedule(yn6Var, j, timeUnit));
    }
}
