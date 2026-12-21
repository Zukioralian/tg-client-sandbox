package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class ho9 implements ow7 {
    public final WeakReference a;
    public final qm9 b = new qm9(this);

    public ho9(dh9 dh9Var) {
        this.a = new WeakReference(dh9Var);
    }

    @Override // ow7
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        dh9 dh9Var = (dh9) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (!cancel || dh9Var == null) {
            return cancel;
        }
        dh9Var.a = null;
        dh9Var.b = null;
        dh9Var.c.i(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof a38;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
