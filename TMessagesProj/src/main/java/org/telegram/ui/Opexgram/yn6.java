package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

public final class yn6 extends oz1 implements RunnableFuture {
    public volatile xn6 l;

    public yn6(Callable callable) {
        this.l = new xn6(this, callable);
    }

    @Override // q1
    public final void d() {
        xn6 xn6Var;
        Object obj = this.a;
        if ((obj instanceof e1) && ((e1) obj).a && (xn6Var = this.l) != null) {
            d80 d80Var = xn6.e;
            d80 d80Var2 = xn6.d;
            Runnable runnable = (Runnable) xn6Var.get();
            if (runnable instanceof Thread) {
                dm2 dm2Var = new dm2(xn6Var);
                dm2Var.a(Thread.currentThread());
                if (xn6Var.compareAndSet(runnable, dm2Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) xn6Var.getAndSet(d80Var2)) == d80Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.l = null;
    }

    @Override // q1
    public final String j() {
        xn6 xn6Var = this.l;
        if (xn6Var == null) {
            return super.j();
        }
        return "task=[" + xn6Var + "]";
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
