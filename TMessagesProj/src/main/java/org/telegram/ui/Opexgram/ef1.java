package org.telegram.ui.Opexgram;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class ef1 extends w2 implements ScheduledFuture {
    public final ScheduledFuture l;

    public ef1(df1 df1Var) {
        this.l = df1Var.a(new j53((Object) this, (byte) 12));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object value) {
        Delayed delayed = (Delayed) value;
        return this.l.compareTo(delayed);
    }

    @Override // w2
    public final void d() {
        ScheduledFuture scheduledFuture = this.l;
        Object obj = this.a;
        scheduledFuture.cancel((obj instanceof p2) && ((p2) obj).a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.l.getDelay(timeUnit);
    }
}
