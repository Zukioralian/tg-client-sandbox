package org.telegram.ui.Opexgram;

public final class xs7 implements Runnable {
    public final ky7 a;
    public final ow7 b;

    public xs7(ky7 ky7Var, ow7 ow7Var) {
        this.a = ky7Var;
        this.b = ow7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            ow7 ow7Var = this.b;
            if (ot7.h.f(this.a, this, ky7.h(ow7Var))) {
                ky7.j(this.a);
            }
        }
    }
}
