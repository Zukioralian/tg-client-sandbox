package org.telegram.ui.Opexgram;

public final class fr6 implements r21, s21 {
    public static final fr6 a = new fr6();

    @Override // t21
    public final Object fold(Object obj, j42 j42Var) {
        return j42Var.invoke(obj, this);
    }

    @Override // t21
    public final r21 get(s21 s21Var) {
        return v08.a(this, s21Var);
    }

    @Override // t21
    public final t21 minusKey(s21 s21Var) {
        return v08.b(this, s21Var);
    }

    @Override // t21
    public final t21 plus(t21 t21Var) {
        return v08.c(this, t21Var);
    }

    @Override // r21
    public final s21 getKey() {
        return this;
    }
}
