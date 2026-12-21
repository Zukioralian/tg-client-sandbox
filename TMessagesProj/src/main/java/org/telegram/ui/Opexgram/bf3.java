package org.telegram.ui.Opexgram;

public final class bf3 extends ug3 {
    public final String a;
    public final af3 b;

    public bf3(String str, af3 af3Var) {
        this.a = str;
        this.b = af3Var;
    }

    @Override // ug3
    public final void f(int i) {
        af3 af3Var;
        String str = this.a;
        if (str == null || (af3Var = this.b) == null) {
            return;
        }
        af3Var.q(i, str);
    }

    @Override // ug3
    public final void i(int i) {
        af3 af3Var;
        String str = this.a;
        if (str == null || (af3Var = this.b) == null) {
            return;
        }
        af3Var.r(i, str);
    }
}
