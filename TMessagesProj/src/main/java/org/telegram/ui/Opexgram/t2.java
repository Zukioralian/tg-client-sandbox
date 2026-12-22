package org.telegram.ui.Opexgram;

public final class t2 implements Runnable {
    public final zd5 a;
    public final hx2 b;

    public t2(zd5 zd5Var, hx2 hx2Var) {
        this.a = zd5Var;
        this.b = hx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (w2.f.b(this.a, this, w2.h(this.b))) {
                w2.e(this.a);
            }
        }
    }
}
