package org.telegram.ui.Opexgram;
import android.text.TextUtils;

public final /* synthetic */ class fj3 implements oj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fj3(pj3 pj3Var, Object obj, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = obj;
    }

    @Override // oj3
    public final void a(rh3 rh3Var) {
        byte b = this.a;
        Object obj = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                ((gw0) obj).e(wi3Var.t);
                break;
            default:
                String str = ((hd3) obj).a;
                if (TextUtils.isEmpty(str)) {
                    ak7.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    wi3 wi3Var2 = pj3Var.i;
                    wi3Var2.t();
                    ky4 ky4Var = wi3Var2.t;
                    if (ky4Var.f0(17)) {
                        kg6 q0 = ky4Var.q0();
                        jg6 jg6Var = new jg6();
                        for (int i = 0; i < q0.o(); i++) {
                            if (TextUtils.equals(q0.m(i, jg6Var, 0L).b.a, str)) {
                                ky4Var.H(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        ak7.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
