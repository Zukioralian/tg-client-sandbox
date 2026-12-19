package org.telegram.ui.Opexgram;

public abstract class v0 {
    public boolean b(zx zxVar) {
        return this instanceof ey;
    }

    public boolean c() {
        return this instanceof bd6;
    }

    public abstract zx e();

    public boolean f() {
        return this instanceof ey;
    }

    public cv0 h(jk1 jk1Var) {
        char charAt;
        int i = jk1Var.e;
        String str = jk1Var.a;
        if (jk1Var.g >= 4 || i >= str.length() || str.charAt(i) != '>') {
            return null;
        }
        int i2 = jk1Var.c + jk1Var.g;
        int i3 = i2 + 1;
        String str2 = jk1Var.a;
        int i4 = i + 1;
        if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
            i3 = i2 + 2;
        }
        return new cv0(-1, i3, false);
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(sk2 sk2Var) {
    }
}
