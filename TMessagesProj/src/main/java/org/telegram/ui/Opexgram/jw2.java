package org.telegram.ui.Opexgram;

public final class jw2 {
    public final gw2 a;
    public final kt6 b = new kt6(0.0f);
    public final kt6 c = new kt6(0.0f);
    public final kt6 d = new kt6(0.0f);
    public final kt6 e = new kt6(0.0f);
    public final kt6 f = new kt6(0.0f);
    public final kt6 g = new kt6(0.0f);

    public jw2(kw2 kw2Var, gw2 gw2Var) {
        this.a = gw2Var;
    }

    public final void a(int i, boolean z) {
        kt6 kt6Var = this.c;
        kt6 kt6Var2 = this.b;
        if (z) {
            kt6Var2.c = i;
            kt6Var.c = i > 0 ? 1.0f : 0.0f;
        } else {
            kt6Var2.d(i);
            kt6Var.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
