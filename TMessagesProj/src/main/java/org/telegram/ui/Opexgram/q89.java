package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;

public final class q89 extends x41 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q89(byte b) {
        super((byte) 2);
        this.b = b;
    }

    @Override // x41
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                a69 a69Var = (a69) obj;
                ov3 c = ov3.c();
                return new m79(c.b(), (du5) c.a(du5.class), new s69(ov3.c().b(), a69Var), a69Var.a);
            case 1:
                ov3 c2 = ov3.c();
                return new za9(c2.b(), (du5) c2.a(du5.class), new qa9(ov3.c().b(), (da9) obj));
            case 2:
                ov3 c3 = ov3.c();
                return new vd9(c3.b(), (du5) c3.a(du5.class), new jd9(ov3.c().b(), (cd9) obj));
            case 3:
                ov3 c4 = ov3.c();
                Context b = ov3.c().b();
                ArrayList arrayList = new ArrayList();
                ((gm9) obj).getClass();
                ke2 ke2Var = new ke2((byte) 29);
                w60 w60Var = w60.e;
                pn6.b(b);
                pn6.a().c(w60Var);
                w60.d.contains(new lp1("json"));
                arrayList.add(ke2Var);
                return new gn9(c4.b(), (du5) c4.a(du5.class));
            default:
                ov3 c5 = ov3.c();
                return new so9(c5.b(), (du5) c5.a(du5.class), new no9(ov3.c().b(), (fo9) obj));
        }
    }
}
