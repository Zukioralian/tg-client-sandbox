package org.telegram.ui.Opexgram;

public final class lv2 extends n14 {
    public final String f;
    public final String g;

    public lv2(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    @Override // n14
    public final void a(a3 a3Var) {
        a3Var.visit(this);
    }

    @Override // n14
    public final String d() {
        return "destination=" + this.f + ", title=" + this.g;
    }
}
