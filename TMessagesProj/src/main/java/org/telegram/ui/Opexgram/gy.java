package org.telegram.ui.Opexgram;
import java.util.concurrent.locks.LockSupport;

public final class gy extends z0 {
    public final Thread e;
    public final dq1 f;

    public gy(t21 t21Var, Thread thread, dq1 dq1Var) {
        super(t21Var, true);
        this.e = thread;
        this.f = dq1Var;
    }

    @Override // wo2
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (em2.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
