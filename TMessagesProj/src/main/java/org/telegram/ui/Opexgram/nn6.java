package org.telegram.ui.Opexgram;
import java.util.Set;

public final class nn6 implements mn6 {
    public final Set a;
    public final zr b;
    public final pn6 c;

    public nn6(Set set, zr zrVar, pn6 pn6Var) {
        this.a = set;
        this.b = zrVar;
        this.c = pn6Var;
    }

    public final on6 a(String str, lp1 lp1Var, wm6 wm6Var) {
        Set set = this.a;
        if (set.contains(lp1Var)) {
            return new on6(this.b, str, lp1Var, wm6Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", lp1Var, set));
    }
}
