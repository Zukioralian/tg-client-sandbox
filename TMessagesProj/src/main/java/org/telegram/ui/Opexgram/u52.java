package org.telegram.ui.Opexgram;

public abstract class u52 implements Cloneable {
    public final w52 a;
    public w52 b;

    public u52(w52 w52Var) {
        this.a = w52Var;
        if (w52Var.g()) {
            bq2.j("Default instance must be immutable.");
            throw null;
        }
        this.b = w52Var.i();
    }

    public final w52 a() {
        w52 b = b();
        b.getClass();
        if (w52.f(b, true)) {
            return b;
        }
        throw new jr6();
    }

    public final w52 b() {
        boolean g = this.b.g();
        w52 w52Var = this.b;
        if (!g) {
            return w52Var;
        }
        w52Var.getClass();
        u45 u45Var = u45.c;
        u45Var.getClass();
        u45Var.a(w52Var.getClass()).c(w52Var);
        w52Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        w52 i = this.a.i();
        w52 w52Var = this.b;
        u45 u45Var = u45.c;
        u45Var.getClass();
        u45Var.a(i.getClass()).b(i, w52Var);
        this.b = i;
    }

    public final Object clone() {
        u52 u52Var = (u52) this.a.c(5);
        u52Var.b = b();
        return u52Var;
    }
}
