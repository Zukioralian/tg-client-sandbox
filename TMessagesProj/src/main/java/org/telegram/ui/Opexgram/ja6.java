package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class ja6 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ ja6(wm wmVar) {
        this.a = wmVar.a;
        this.b = wmVar.b;
        this.c = wmVar.c;
    }

    public final km9 a() {
        wv0 wv0Var = new wv0();
        Boolean bool = Boolean.FALSE;
        wv0Var.a = bool;
        wv0Var.b = Boolean.valueOf(this.a);
        wv0Var.c = Boolean.valueOf(this.b);
        wv0Var.d = bool;
        wv0Var.e = Boolean.valueOf(this.c);
        return new km9(wv0Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ja6)) {
            return false;
        }
        ja6 ja6Var = (ja6) obj;
        return this.a == ja6Var.a && this.b == ja6Var.b && this.c == ja6Var.c && rx8.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
