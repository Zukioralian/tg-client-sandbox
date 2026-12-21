package org.telegram.ui.Opexgram;

public final class wk1 implements t21 {
    public final /* synthetic */ t21 a;
    public final Throwable b;

    public wk1(t21 t21Var, Throwable th) {
        this.a = t21Var;
        this.b = th;
    }

    @Override // t21
    public final Object fold(Object obj, j42 j42Var) {
        return this.a.fold(obj, j42Var);
    }

    @Override // t21
    public final r21 get(s21 s21Var) {
        return this.a.get(s21Var);
    }

    @Override // t21
    public final t21 minusKey(s21 s21Var) {
        return this.a.minusKey(s21Var);
    }

    @Override // t21
    public final t21 plus(t21 t21Var) {
        return this.a.plus(t21Var);
    }
}
