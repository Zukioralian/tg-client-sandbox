package org.telegram.ui.Opexgram;
import java.util.List;

public final class zm5 {
    public final /* synthetic */ byte a;
    public final List b;
    public final fm6[] c;
    public final gf d;

    public zm5(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new fm6[list.size()];
                gf gfVar = new gf((ic5) new o76(this, (byte) 16));
                this.d = gfVar;
                gfVar.k(3);
                break;
            default:
                this.b = list;
                this.c = new fm6[list.size()];
                this.d = new gf((ic5) new qg5(this, (byte) 11));
                break;
        }
    }

    public final void a(long j, sr4 sr4Var) {
        if (sr4Var.a() >= 9) {
            int m = sr4Var.m();
            int m2 = sr4Var.m();
            int A = sr4Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, sr4Var);
            }
        }
    }

    public final void b(zs1 zs1Var, bo6 bo6Var) {
        byte b = this.a;
        List list = this.b;
        fm6[] fm6VarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < fm6VarArr.length; i++) {
                    bo6Var.a();
                    bo6Var.b();
                    fm6 track = zs1Var.track(bo6Var.d, 3);
                    t02 t02Var = (t02) list.get(i);
                    String str = t02Var.t;
                    wy8.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = t02Var.a;
                    if (str2 == null) {
                        bo6Var.b();
                        str2 = bo6Var.e;
                    }
                    s02 s02Var = new s02();
                    s02Var.a = str2;
                    s02Var.r = ev3.n("video/mp2t");
                    s02Var.s = ev3.n(str);
                    s02Var.e = t02Var.e;
                    s02Var.d = t02Var.d;
                    s02Var.S = t02Var.T;
                    s02Var.v = t02Var.w;
                    s47.q(s02Var, track);
                    fm6VarArr[i] = track;
                }
                break;
            default:
                for (int i2 = 0; i2 < fm6VarArr.length; i2++) {
                    bo6Var.a();
                    bo6Var.b();
                    fm6 track2 = zs1Var.track(bo6Var.d, 3);
                    t02 t02Var2 = (t02) list.get(i2);
                    String str3 = t02Var2.t;
                    wy8.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    s02 s02Var2 = new s02();
                    bo6Var.b();
                    s02Var2.a = bo6Var.e;
                    s02Var2.r = ev3.n("video/mp2t");
                    s02Var2.s = ev3.n(str3);
                    s02Var2.e = t02Var2.e;
                    s02Var2.d = t02Var2.d;
                    s02Var2.S = t02Var2.T;
                    s02Var2.v = t02Var2.w;
                    s47.q(s02Var2, track2);
                    fm6VarArr[i2] = track2;
                }
                break;
        }
    }
}
