package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;

public final class xa7 extends e49 {
    public final WeakReference a;

    public xa7(ya7 ya7Var) {
        this.a = new WeakReference(ya7Var);
    }

    @Override // e49
    public final void a() {
        ya7 ya7Var = (ya7) this.a.get();
        if (ya7Var == null) {
            return;
        }
        ya7Var.h();
    }
}
