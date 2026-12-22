package org.telegram.ui.Opexgram;

public abstract class b77 {
    public final l77 a;
    public ml2[] b;

    public b77() {
        this(new l77());
    }

    public final void a() {
        ml2[] ml2VarArr = this.b;
        if (ml2VarArr != null) {
            ml2 ml2Var = ml2VarArr[0];
            ml2 ml2Var2 = ml2VarArr[1];
            l77 l77Var = this.a;
            if (ml2Var2 == null) {
                ml2Var2 = l77Var.a.f(2);
            }
            if (ml2Var == null) {
                ml2Var = l77Var.a.f(1);
            }
            g(ml2.a(ml2Var, ml2Var2));
            ml2 ml2Var3 = this.b[u39.a(16)];
            if (ml2Var3 != null) {
                f(ml2Var3);
            }
            ml2 ml2Var4 = this.b[u39.a(32)];
            if (ml2Var4 != null) {
                d(ml2Var4);
            }
            ml2 ml2Var5 = this.b[u39.a(64)];
            if (ml2Var5 != null) {
                h(ml2Var5);
            }
        }
    }

    public abstract l77 b();

    public void c(int i, ml2 ml2Var) {
        if (this.b == null) {
            this.b = new ml2[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[u39.a(i2)] = ml2Var;
            }
        }
    }

    public abstract void e(ml2 ml2Var);

    public abstract void g(ml2 ml2Var);

    public b77(l77 l77Var) {
        this.a = l77Var;
    }

    public void d(ml2 ml2Var) {
    }

    public void f(ml2 ml2Var) {
    }

    public void h(ml2 ml2Var) {
    }

    public void i(int i, boolean z) {
    }
}
