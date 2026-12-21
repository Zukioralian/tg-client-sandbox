package org.telegram.ui.Opexgram;
import java.util.HashMap;

public final class on6 {
    public final zr a;
    public final String b;
    public final lp1 c;
    public final wm6 d;
    public final pn6 e;

    public on6(zr zrVar, String str, lp1 lp1Var, wm6 wm6Var, pn6 pn6Var) {
        this.a = zrVar;
        this.b = str;
        this.c = lp1Var;
        this.d = wm6Var;
        this.e = pn6Var;
    }

    public final void a(gr grVar) {
        le6 le6Var = new le6((byte) 11);
        pn6 pn6Var = this.e;
        qd1 qd1Var = pn6Var.c;
        o05 o05Var = grVar.c;
        di a = zr.a();
        zr zrVar = this.a;
        a.V(zrVar.a);
        a.d = o05Var;
        a.c = zrVar.b;
        zr p = a.p();
        ag agVar = new ag();
        agVar.f = new HashMap();
        agVar.d = Long.valueOf(pn6Var.a.f());
        agVar.e = Long.valueOf(pn6Var.b.f());
        agVar.a = this.b;
        agVar.c = new hp1(this.c, (byte[]) this.d.apply(grVar.b));
        agVar.b = grVar.a;
        qd1Var.b.execute(new oz0(qd1Var, p, le6Var, agVar.d()));
    }
}
