package org.telegram.ui.Opexgram;

public abstract class x98 implements Cloneable {
    public final wb8 a;
    public wb8 b;

    public x98(wb8 wb8Var) {
        this.a = wb8Var;
        if (wb8Var.m()) {
            bq2.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (wb8) wb8Var.d(4);
    }

    public final wb8 a() {
        boolean m = this.b.m();
        wb8 wb8Var = this.b;
        if (m) {
            wb8Var.getClass();
            ck8.c.a(wb8Var.getClass()).zzf(wb8Var);
            wb8Var.j();
            wb8Var = this.b;
        }
        wb8Var.getClass();
        if (wb8.c(wb8Var, true)) {
            return wb8Var;
        }
        throw new on8();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        wb8 wb8Var = (wb8) this.a.d(4);
        ck8.c.a(wb8Var.getClass()).zzg(wb8Var, this.b);
        this.b = wb8Var;
    }

    public final Object clone() {
        x98 x98Var = (x98) this.a.d(5);
        boolean m = this.b.m();
        wb8 wb8Var = this.b;
        if (m) {
            wb8Var.getClass();
            ck8.c.a(wb8Var.getClass()).zzf(wb8Var);
            wb8Var.j();
            wb8Var = this.b;
        }
        x98Var.b = wb8Var;
        return x98Var;
    }
}
