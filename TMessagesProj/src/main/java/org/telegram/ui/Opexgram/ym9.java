package org.telegram.ui.Opexgram;

public final class ym9 extends rl9 implements Runnable {
    public final Runnable l;

    public ym9(Runnable runnable) {
        runnable.getClass();
        this.l = runnable;
    }

    @Override // rl9
    public final String c() {
        return x93.j("task=[", this.l.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.l.run();
        } catch (Error | RuntimeException e) {
            if (rl9.f.f(this, null, new kl9(e))) {
                rl9.g(this);
            }
            throw e;
        }
    }
}
