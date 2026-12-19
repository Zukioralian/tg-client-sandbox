package org.telegram.ui.Opexgram;
import android.os.Looper;

public final class iy4 {
    public final hy4 a;
    public final gs1 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public iy4(gs1 gs1Var, hy4 hy4Var, kg6 kg6Var, int i, Looper looper) {
        this.b = gs1Var;
        this.a = hy4Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        wy8.p(!this.f);
        this.f = true;
        gs1 gs1Var = this.b;
        if (!gs1Var.V && gs1Var.n.getThread().isAlive()) {
            gs1Var.h.c(14, this).b();
        } else {
            ak7.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
