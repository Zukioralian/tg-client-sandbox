package org.telegram.ui.Opexgram;

public final class zx2 extends ay2 implements nu2 {
    public final qu2 e;
    public final /* synthetic */ by2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx2(by2 by2Var, qu2 qu2Var, q44 q44Var) {
        super(by2Var, q44Var);
        this.f = by2Var;
        this.e = qu2Var;
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        qu2 qu2Var2 = this.e;
        hu2 hu2Var = ((su2) qu2Var2.getLifecycle()).b;
        if (hu2Var == hu2.a) {
            this.f.g(this.a);
            return;
        }
        hu2 hu2Var2 = null;
        while (hu2Var2 != hu2Var) {
            a(e());
            hu2Var2 = hu2Var;
            hu2Var = ((su2) qu2Var2.getLifecycle()).b;
        }
    }

    @Override // ay2
    public final void c() {
        this.e.getLifecycle().b(this);
    }

    @Override // ay2
    public final boolean d(qu2 qu2Var) {
        return this.e == qu2Var;
    }

    @Override // ay2
    public final boolean e() {
        return ((su2) this.e.getLifecycle()).b.compareTo(hu2.d) >= 0;
    }
}
