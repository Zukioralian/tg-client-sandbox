package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final /* synthetic */ class aj3 implements oj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;

    public /* synthetic */ aj3(pj3 pj3Var, f85 f85Var) {
        this.a = (byte) 1;
        this.b = pj3Var;
    }

    @Override // oj3
    public final void a(rh3 rh3Var) {
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                pj3Var.i.m(rh3Var);
                break;
            case 1:
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                if (wi3Var.t.K0() != null) {
                    do9 do9Var = wi3Var.e;
                    wi3Var.q(rh3Var);
                    do9Var.getClass();
                    lo8.c(new rr5(-6));
                    break;
                }
                break;
            case 2:
                wi3 wi3Var2 = pj3Var.i;
                wi3Var2.t();
                wi3Var2.t.M();
                break;
            case 3:
                wi3 wi3Var3 = pj3Var.i;
                wi3Var3.t();
                wi3Var3.t.u();
                break;
            case 4:
                wi3 wi3Var4 = pj3Var.i;
                wi3Var4.t();
                wi3Var4.t.D0();
                break;
            case 5:
                wi3 wi3Var5 = pj3Var.i;
                wi3Var5.t();
                wi3Var5.t.C0();
                break;
            case 6:
                wi3 wi3Var6 = pj3Var.i;
                wi3Var6.getClass();
                hj2 c = lo8.c(Boolean.TRUE);
                ri3 ri3Var = new ri3(wi3Var6, rh3Var, true);
                c.a(new z42(c, ri3Var, (byte) 0), new zr0(wi3Var6, (byte) 3));
                break;
            case 7:
                wi3 wi3Var7 = pj3Var.i;
                wi3Var7.t();
                wi3Var7.t.a();
                break;
            case 8:
                wi3 wi3Var8 = pj3Var.i;
                wi3Var8.t();
                wi3Var8.t.stop();
                break;
            case 9:
                wi3 wi3Var9 = pj3Var.i;
                wi3Var9.t();
                ky4 ky4Var = wi3Var9.t;
                if (!et6.d0(ky4Var, wi3Var9.p)) {
                    if (ky4Var != null && ky4Var.f0(1)) {
                        ky4Var.pause();
                        break;
                    }
                } else {
                    et6.L(ky4Var);
                    break;
                }
                break;
            case 10:
                wi3 wi3Var10 = pj3Var.i;
                wi3Var10.t();
                wi3Var10.t.B0();
                break;
            case 11:
                wi3 wi3Var11 = pj3Var.i;
                wi3Var11.t();
                wi3Var11.t.W();
                break;
            default:
                wi3 wi3Var12 = pj3Var.i;
                wi3Var12.t();
                ky4 ky4Var2 = wi3Var12.t;
                String str = et6.a;
                if (ky4Var2 != null && ky4Var2.f0(1)) {
                    ky4Var2.pause();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ aj3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    public /* synthetic */ aj3(pj3 pj3Var, lr5 lr5Var, Bundle bundle) {
        this.a = (byte) 0;
        this.b = pj3Var;
    }
}
