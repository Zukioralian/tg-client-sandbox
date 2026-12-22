package org.telegram.ui.Opexgram;

public final class sr6 extends w21 {
    public static final sr6 c = new sr6();

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        pd1.d.c.b(runnable, true);
    }

    @Override // w21
    public final w21 e(int i) {
        qt8.a(i);
        return i >= ud6.d ? this : super.e(i);
    }

    @Override // w21
    public final String toString() {
        return "Dispatchers.IO";
    }
}
