package org.telegram.ui.Opexgram;

public final class nw2 extends v0 {
    public final lw2 a;
    public boolean b;
    public int c;

    public nw2(lw2 lw2Var) {
        this.a = lw2Var;
    }

    @Override // v0
    public final boolean b(zx zxVar) {
        if (!(zxVar instanceof sw2)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return cv0.a(jk1Var.b);
    }
}
