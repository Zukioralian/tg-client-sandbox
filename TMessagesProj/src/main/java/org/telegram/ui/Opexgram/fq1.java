package org.telegram.ui.Opexgram;

public final class fq1 extends gq1 {
    public final pg6 c;

    public fq1(long j, pg6 pg6Var) {
        super(j);
        this.c = pg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // gq1
    public final String toString() {
        return super.toString() + this.c;
    }
}
