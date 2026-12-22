package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

public final class dn9 extends rl9 implements RunnableFuture {
    public volatile xn6 l;

    public dn9(Callable callable) {
        this.l = new xn6(this, callable);
    }

    @Override // rl9
    public final String c() {
        xn6 xn6Var = this.l;
        return xn6Var != null ? x93.j("task=[", xn6Var.toString(), "]") : super.c();
    }

    @Override // rl9
    public final void d() {
        xn6 xn6Var;
        Object obj = this.a;
        if ((obj instanceof jl9) && ((jl9) obj).a && (xn6Var = this.l) != null) {
            d80 d80Var = xn6.h;
            d80 d80Var2 = xn6.f;
            Runnable runnable = (Runnable) xn6Var.get();
            if (runnable instanceof Thread) {
                fm9 fm9Var = new fm9(xn6Var);
                fm9Var.setExclusiveOwnerThread(Thread.currentThread());
                if (xn6Var.compareAndSet(runnable, fm9Var)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) xn6Var.getAndSet(d80Var2)) == d80Var) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) xn6Var.getAndSet(d80Var2)) == d80Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.l = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        xn6 xn6Var = this.l;
        if (xn6Var != null) {
            xn6Var.run();
        }
        this.l = null;
    }
}
