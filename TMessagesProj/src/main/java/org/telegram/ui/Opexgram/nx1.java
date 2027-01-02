package org.telegram.ui.Opexgram;
import java.io.IOException;

public final /* synthetic */ class nx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox1 b;

    public /* synthetic */ nx1(ox1 ox1Var, byte b) {
        this.a = b;
        this.b = ox1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tr M;
        tr j;
        int i;
        byte b = this.a;
        ox1 ox1Var = this.b;
        switch (b) {
            case 0:
                ox1Var.c();
                return;
            case 1:
                synchronized (ox1.l) {
                    kx1 kx1Var = ox1Var.a;
                    kx1Var.a();
                    ni3 a = ni3.a(kx1Var.a);
                    try {
                        M = ox1Var.c.M();
                    } finally {
                        if (a != null) {
                            a.D();
                        }
                    }
                }
                try { if (false) OpexgramThrow.declare(qx1.class);
                    int i2 = M.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (ox1Var.d.a(M)) {
                                j = ox1Var.d(M);
                                ox1Var.g(j);
                                ox1Var.b(M, j);
                                if (j.b == 4) {
                                    ox1Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    ox1Var.k(new qx1());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    ox1Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    ox1Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = ox1Var.j(M);
                    ox1Var.g(j);
                    ox1Var.b(M, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (qx1 e) {
                    ox1Var.k(e);
                    return;
                }
            default:
                ox1Var.c();
                return;
        }
    }
}
