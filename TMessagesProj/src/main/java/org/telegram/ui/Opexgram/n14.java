package org.telegram.ui.Opexgram;

public abstract class n14 {
    public n14 a = null;
    public n14 b = null;
    public n14 c = null;
    public n14 d = null;
    public n14 e = null;

    public abstract void a(a3 a3Var);

    public final void b(n14 n14Var) {
        n14Var.e();
        n14Var.c(this);
        n14 n14Var2 = this.c;
        if (n14Var2 == null) {
            this.b = n14Var;
            this.c = n14Var;
        } else {
            n14Var2.e = n14Var;
            n14Var.d = n14Var2;
            this.c = n14Var;
        }
    }

    public void c(n14 n14Var) {
        this.a = n14Var;
    }

    public String d() {
        return "";
    }

    public final void e() {
        n14 n14Var = this.d;
        if (n14Var != null) {
            n14Var.e = this.e;
        } else {
            n14 n14Var2 = this.a;
            if (n14Var2 != null) {
                n14Var2.b = this.e;
            }
        }
        n14 n14Var3 = this.e;
        if (n14Var3 != null) {
            n14Var3.d = n14Var;
        } else {
            n14 n14Var4 = this.a;
            if (n14Var4 != null) {
                n14Var4.c = n14Var;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public final String toString() {
        return getClass().getSimpleName() + "{" + d() + "}";
    }
}
