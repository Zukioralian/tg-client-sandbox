package org.telegram.ui.Opexgram;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;

public final class fm9 extends AbstractOwnableSynchronizer implements Runnable {
    public final xn6 a;

    public /* synthetic */ fm9(xn6 xn6Var) {
        this.a = xn6Var;
    }

    public static void a(fm9 blocker, Thread owner) {
        blocker.setExclusiveOwnerThread(owner);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
