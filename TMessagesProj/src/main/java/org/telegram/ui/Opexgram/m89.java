package org.telegram.ui.Opexgram;
import android.content.Context;

public final class m89 implements i79 {
    public final ut2 a;
    public final a69 b;

    public m89(Context context, a69 a69Var) {
        this.b = a69Var;
        w60 w60Var = w60.e;
        pn6.b(context);
        nn6 c = pn6.a().c(w60Var);
        if (w60.d.contains(new lp1("json"))) {
            new ut2(new c89(c, (byte) 0));
        }
        this.a = new ut2(new c89(c, (byte) 1));
    }

    @Override // i79
    public final void a(zk zkVar) {
        this.b.getClass();
        ((on6) this.a.get()).a(zkVar.b ? new gr(null, zkVar.d(), o05.a, null) : new gr(null, zkVar.d(), o05.b, null));
    }
}
