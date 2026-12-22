package org.telegram.ui.Opexgram;

public final class eq1 extends gq1 {
    public final c90 c;
    public final /* synthetic */ iq1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq1(iq1 iq1Var, long j, c90 c90Var) {
        super(j);
        this.d = iq1Var;
        this.c = c90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // gq1
    public final String toString() {
        return super.toString() + this.c;
    }
}
