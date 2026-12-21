package org.telegram.ui.Opexgram;
import android.os.RemoteException;

public final /* synthetic */ class pi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi3 b;

    public /* synthetic */ pi3(wi3 wi3Var, byte b) {
        this.a = b;
        this.b = wi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi3 wi3Var = this.b;
        switch (b) {
            case 0:
                wi3Var.getClass();
                return;
            case 1:
                synchronized (wi3Var.a) {
                    if (wi3Var.v) {
                        return;
                    }
                    final qr5 J0 = wi3Var.t.J0();
                    if (!wi3Var.c.hasMessages(1)) {
                        qr5 qr5Var = wi3Var.s.c;
                        yx4 yx4Var = J0.a;
                        int i = yx4Var.b;
                        yx4 yx4Var2 = qr5Var.a;
                        if (i == yx4Var2.b && yx4Var.e == yx4Var2.e && yx4Var.h == yx4Var2.h && yx4Var.i == yx4Var2.i) {
                            di diVar = wi3Var.g.b;
                            sj2 z = diVar.z();
                            for (int i2 = 0; i2 < z.size(); i2++) {
                                final rh3 rh3Var = (rh3) z.get(i2);
                                diVar.Z();
                                final boolean M = diVar.M(rh3Var, 16);
                                final boolean M2 = diVar.M(rh3Var, 17);
                                wi3Var.c(rh3Var, new vi3() { // from class: qi3
                                    @Override // vi3
                                    public final void a(qh3 qh3Var, int i3) {
                                        qh3Var.i(i3, qr5.this, M, M2, rh3Var.c);
                                    }
                                });
                            }
                            try {
                                wi3Var.h.k.i(0, J0, true, true, 0);
                            } catch (RemoteException e) {
                                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
                            }
                        }
                    }
                    wi3Var.r();
                    return;
                }
            default:
                wi3Var.r();
                return;
        }
    }
}
