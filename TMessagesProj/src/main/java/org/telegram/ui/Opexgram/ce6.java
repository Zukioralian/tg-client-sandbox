package org.telegram.ui.Opexgram;

public final class ce6 extends n14 {
    public String f;

    public ce6(String str) {
        this.f = str;
    }

    @Override // n14
    public final void a(a3 a3Var) {
        a3Var.visit(this);
    }

    @Override // n14
    public final String d() {
        return "literal=" + this.f;
    }
}
