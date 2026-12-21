package org.telegram.ui.Opexgram;

public final class tw2 extends v0 {
    public final sw2 a = new sw2();
    public final int b;
    public boolean c;

    public tw2(int i) {
        this.b = i;
    }

    @Override // v0
    public final boolean b(zx zxVar) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final boolean f() {
        return true;
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        if (jk1Var.h) {
            if (this.a.b == null) {
                return null;
            }
            zx e = jk1Var.h().e();
            this.c = (e instanceof or4) || (e instanceof sw2);
            return cv0.a(jk1Var.e);
        }
        int i = jk1Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cv0(-1, jk1Var.c + i2, false);
        }
        return null;
    }
}
