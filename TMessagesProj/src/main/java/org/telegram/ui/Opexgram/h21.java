package org.telegram.ui.Opexgram;

public final class h21 implements b31 {
    public final t21 a;

    public h21(t21 t21Var) {
        this.a = t21Var;
    }

    @Override // b31
    public final t21 c() {
        return this.a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.a + ')';
    }
}
