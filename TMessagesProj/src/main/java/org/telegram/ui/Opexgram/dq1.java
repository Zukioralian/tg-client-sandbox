package org.telegram.ui.Opexgram;

public abstract class dq1 extends w21 {
    public static final /* synthetic */ int f = 0;
    public long c;
    public boolean d;
    public li e;

    public final void f(boolean z) {
        long j = this.c - (z ? 4294967296L : 1L);
        this.c = j;
        if (j > 0 || !this.d) {
            return;
        }
        shutdown();
    }

    public final void g(boolean z) {
        this.c = (z ? 4294967296L : 1L) + this.c;
        if (z) {
            return;
        }
        this.d = true;
    }

    public abstract long h();

    public final boolean i() {
        li liVar = this.e;
        if (liVar == null) {
            return false;
        }
        ak1 ak1Var = (ak1) (liVar.isEmpty() ? null : liVar.removeFirst());
        if (ak1Var == null) {
            return false;
        }
        ak1Var.run();
        return true;
    }

    public abstract void shutdown();
}
