package org.telegram.ui.Opexgram;

public final class is6 implements r21 {
    public final is6 a;
    public final z91 b;

    public is6(is6 is6Var, z91 z91Var) {
        this.a = is6Var;
        this.b = z91Var;
    }

    public final void a(z91 z91Var) {
        if (this.b == z91Var) {
            le6.f("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        is6 is6Var = this.a;
        if (is6Var != null) {
            is6Var.a(z91Var);
        }
    }

    @Override // t21
    public final Object fold(Object obj, j42 j42Var) {
        return j42Var.invoke(obj, this);
    }

    @Override // t21
    public final r21 get(s21 s21Var) {
        return v08.a(this, s21Var);
    }

    @Override // r21
    public final s21 getKey() {
        return cp9.d;
    }

    @Override // t21
    public final t21 minusKey(s21 s21Var) {
        return v08.b(this, s21Var);
    }

    @Override // t21
    public final t21 plus(t21 t21Var) {
        return v08.c(this, t21Var);
    }
}
