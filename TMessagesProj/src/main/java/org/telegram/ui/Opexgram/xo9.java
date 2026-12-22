package org.telegram.ui.Opexgram;
import android.content.Context;

public final class xo9 implements mo9 {
    public final ut2 a;
    public final fo9 b;

    public xo9(Context context, fo9 fo9Var) {
        this.b = fo9Var;
        w60 w60Var = w60.e;
        pn6.b(context);
        nn6 c = pn6.a().c(w60Var);
        if (w60.d.contains(new lp1("json"))) {
            new ut2(new c89(c, (byte) 6));
        }
        this.a = new ut2(new c89(c, (byte) 7));
    }

    @Override // mo9
    public final void a(zk zkVar) {
        this.b.getClass();
        ((on6) this.a.get()).a(zkVar.b ? new gr(null, zkVar.d(), o05.a, null) : new gr(null, zkVar.d(), o05.b, null));
    }
}
