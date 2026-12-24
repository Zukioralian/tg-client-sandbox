package org.telegram.ui.Opexgram;
import java.util.LinkedHashMap;

public final class mh4 {
    public final long a;
    public final boolean b;
    public final float c;
    public final wd2[] d;
    public final boolean[] e;

    public mh4(long j) {
        this.a = j;
        nh4.d();
        this.b = nh4.h;
        this.c = nh4.i / 100.0f;
        LinkedHashMap<String, lh4> linkedHashMap = nh4.b;
        this.d = new wd2[linkedHashMap.size()];
        this.e = new boolean[linkedHashMap.size()];
        for (lh4 lh4Var : linkedHashMap.values()) {
            wd2[] wd2VarArr = this.d;
            int i = lh4Var.f;
            wd2VarArr[i] = nh4.j[i] ? nh4.k[i] : wd2.n;
            this.e[i] = lh4Var.e;
        }
    }
}
