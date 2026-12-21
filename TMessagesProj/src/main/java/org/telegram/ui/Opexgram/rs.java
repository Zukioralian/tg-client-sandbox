package org.telegram.ui.Opexgram;

public final class rs implements y80 {
    public final qs[] a;

    public rs(qs[] qsVarArr) {
        this.a = qsVarArr;
    }

    @Override // y80
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (qs qsVar : this.a) {
            ek1 ek1Var = qsVar.f;
            if (ek1Var == null) {
                em2.c("handle");
                throw null;
            }
            ek1Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
