package org.telegram.ui.Opexgram;

public final class vy2 extends ay3 {
    public final md7 l;
    public qu2 m;
    public k50 n;

    public vy2(md7 md7Var) {
        this.l = md7Var;
        if (md7Var.a == null) {
            md7Var.a = this;
        } else {
            le6.f("There is already a listener registered");
            throw null;
        }
    }

    @Override // by2
    public final void e() {
        md7 md7Var = this.l;
        md7Var.b = true;
        md7Var.d = false;
        md7Var.c = false;
        md7Var.i.drainPermits();
        md7Var.c();
    }

    @Override // by2
    public final void f() {
        this.l.b = false;
    }

    @Override // by2
    public final void g(q44 q44Var) {
        super.g(q44Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        qu2 qu2Var = this.m;
        k50 k50Var = this.n;
        if (qu2Var == null || k50Var == null) {
            return;
        }
        super.g(k50Var);
        d(qu2Var, k50Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
