package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class c80 implements hx2 {
    public final WeakReference a;
    public final b80 b = new b80(this);

    public c80(a80 a80Var) {
        this.a = new WeakReference(a80Var);
    }

    @Override // hx2
    public final void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        a80 a80Var = (a80) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && a80Var != null) {
            a80Var.a = null;
            a80Var.b = null;
            a80Var.c.k(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
        return this.b.get();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof p2;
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
        try {
        return this.b.get(j, timeUnit);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
