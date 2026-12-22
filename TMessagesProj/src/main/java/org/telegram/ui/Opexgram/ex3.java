package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class ex3 {
    public final xl6 a;
    public final gm6 b;
    public final fm6 c;
    public final wn6 d;
    public final boolean e;
    public final boolean f;
    public int g;
    public t02 h;

    public ex3(xl6 xl6Var, gm6 gm6Var, fm6 fm6Var) {
        this.a = xl6Var;
        this.b = gm6Var;
        this.c = fm6Var;
        int i = xl6Var.b;
        t02 t02Var = xl6Var.g;
        this.e = i == 2;
        this.f = Objects.equals(t02Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(t02Var.t) ? new wn6() : null;
    }
}
