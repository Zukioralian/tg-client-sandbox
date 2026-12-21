package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public abstract class xc5 {
    public final t02 a;
    public final sj2 b;
    public final long c;
    public final List d;
    public final c85 e;

    public xc5(t02 t02Var, sj2 sj2Var, ym5 ym5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        wy8.g(!sj2Var.isEmpty());
        this.a = t02Var;
        this.b = sj2.q(sj2Var);
        this.d = Collections.unmodifiableList(arrayList);
        this.e = ym5Var.b(this);
        long j = ym5Var.c;
        long j2 = ym5Var.b;
        String str = et6.a;
        this.c = et6.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract t71 c();

    public c85 d() {
        return null;
    }
}
