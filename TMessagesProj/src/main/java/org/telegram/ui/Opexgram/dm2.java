package org.telegram.ui.Opexgram;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;

public final class dm2 extends AbstractOwnableSynchronizer implements Runnable {
    public final xn6 a;

    public dm2(xn6 xn6Var) {
        this.a = xn6Var;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
