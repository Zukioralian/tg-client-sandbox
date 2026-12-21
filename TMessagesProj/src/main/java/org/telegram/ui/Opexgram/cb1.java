package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class cb1 {
    public final t02 a;
    public final t02 b;
    public final int c;
    public final int d;
    public final en e;
    public final zn f;
    public final kg6 g;
    public final Object h;

    public cb1(t02 t02Var, t02 t02Var2, int i, int i2, en enVar, zn znVar, kg6 kg6Var, Object obj) {
        this.a = t02Var;
        this.b = t02Var2;
        this.c = i;
        this.d = i2;
        this.e = enVar;
        this.f = znVar;
        this.g = kg6Var;
        this.h = obj;
    }

    public final cb1 a(en enVar) {
        return new cb1(this.a, this.b, this.c, this.d, enVar, this.f, this.g, this.h);
    }

    public final boolean b() {
        return Objects.equals(this.a.t, "audio/raw");
    }
}
