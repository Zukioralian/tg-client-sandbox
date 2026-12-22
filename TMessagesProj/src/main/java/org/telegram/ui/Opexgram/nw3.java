package org.telegram.ui.Opexgram;

public final class nw3 extends m1 implements Runnable {
    public final Runnable l;

    public nw3(Runnable runnable) {
        runnable.getClass();
        this.l = runnable;
    }

    @Override // q1
    public final String j() {
        return "task=[" + this.l + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.l.run();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
