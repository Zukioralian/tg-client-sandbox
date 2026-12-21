package org.telegram.ui.Opexgram;

public final class pg6 extends mk5 implements Runnable {
    public final long f;

    public pg6(long j, j21 j21Var) {
        super(j21Var, j21Var.getContext());
        this.f = j;
    }

    @Override // z0, wo2
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi8.b(this.d);
        i(new og6("Timed out waiting for " + this.f + " ms", this));
    }
}
