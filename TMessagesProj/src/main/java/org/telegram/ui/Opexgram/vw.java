package org.telegram.ui.Opexgram;

public final class vw implements q44 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx b;

    public /* synthetic */ vw(dx dxVar, byte b) {
        this.a = b;
        this.b = dxVar;
    }

    @Override // q44
    public final void L(Object obj) {
        byte b = this.a;
        String str = null;
        dx dxVar = this.b;
        switch (b) {
            case 0:
                ix ixVar = (ix) obj;
                if (ixVar != null) {
                    dxVar.o(ixVar);
                    px pxVar = dxVar.b;
                    ay3 ay3Var = pxVar.p;
                    if (ay3Var == null) {
                        ay3Var = new ay3();
                        pxVar.p = ay3Var;
                    }
                    px.f(ay3Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (dxVar.j()) {
                        dxVar.l();
                    } else {
                        px pxVar2 = dxVar.b;
                        String str2 = pxVar2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            kx kxVar = pxVar2.d;
                            if (kxVar != null && (str = (String) kxVar.b) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = dxVar.getString(2131689576);
                        }
                        dxVar.m(13, str);
                        dxVar.g(2);
                    }
                    dxVar.b.e(false);
                    break;
                }
                break;
        }
    }
}
