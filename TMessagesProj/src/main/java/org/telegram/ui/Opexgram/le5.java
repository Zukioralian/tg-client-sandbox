package org.telegram.ui.Opexgram;

public abstract class le5 extends ju implements t42 {
    public le5(j21 j21Var) {
        super(j21Var);
        if (j21Var == null || j21Var.getContext() == zo1.a) {
            return;
        }
        bq2.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // t42
    public final int getArity() {
        return 2;
    }

    @Override // j21
    public final t21 getContext() {
        return zo1.a;
    }

    @Override // ju
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ga5.a.getClass();
        return ha5.a(this);
    }
}
