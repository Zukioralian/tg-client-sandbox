package org.telegram.ui.Opexgram;
import java.io.Closeable;

public final class qj5 implements nu2, Closeable {
    public final String a;
    public final pj5 b;
    public boolean c;

    public qj5(String str, pj5 pj5Var) {
        this.a = str;
        this.b = pj5Var;
    }

    public final void a(wj5 wj5Var, iu2 iu2Var) {
        wj5Var.getClass();
        iu2Var.getClass();
        if (this.c) {
            le6.f("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        iu2Var.a(this);
        wj5Var.c(this.a, this.b.e);
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        if (gu2Var == gu2.ON_DESTROY) {
            this.c = false;
            qu2Var.getLifecycle().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
