package org.telegram.ui.Opexgram;

public final class vt1 extends v0 {
    public final ut1 a;
    public String b;
    public final StringBuilder c;

    public vt1(char c, int i, int i2) {
        ut1 ut1Var = new ut1();
        this.a = ut1Var;
        this.c = new StringBuilder();
        ut1Var.f = c;
        ut1Var.g = i;
        ut1Var.h = i2;
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // v0
    public final void d() {
        String a = aq1.a(this.b.trim());
        ut1 ut1Var = this.a;
        ut1Var.i = a;
        ut1Var.j = this.c.toString();
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        int i = jk1Var.e;
        int i2 = jk1Var.b;
        String str = jk1Var.a;
        int i3 = jk1Var.g;
        ut1 ut1Var = this.a;
        if (i3 < 4) {
            char c = ut1Var.f;
            int i4 = ut1Var.g;
            int b = ly8.b(c, str, i, str.length()) - i;
            if (b >= i4 && ly8.c(str, i + b, str.length()) == str.length()) {
                return new cv0(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = ut1Var.h; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return cv0.a(i2);
    }
}
