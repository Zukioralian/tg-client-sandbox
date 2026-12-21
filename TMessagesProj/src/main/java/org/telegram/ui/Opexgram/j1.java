package org.telegram.ui.Opexgram;

public final class j1 implements Runnable {
    public final q1 a;
    public final hx2 b;

    public j1(q1 q1Var, hx2 hx2Var) {
        this.a = q1Var;
        this.b = hx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (q1.f.b(this.a, this, q1.i(this.b))) {
                q1.f(this.a, false);
            }
        }
    }
}
