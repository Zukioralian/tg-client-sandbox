package org.telegram.ui.Opexgram;
import java.util.concurrent.ScheduledFuture;

public final class dk1 implements ek1 {
    public final ScheduledFuture a;

    public dk1(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // ek1
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
