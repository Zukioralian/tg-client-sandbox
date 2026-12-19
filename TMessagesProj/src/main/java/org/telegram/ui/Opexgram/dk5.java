package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final /* synthetic */ class dk5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dk5(gk5 gk5Var, String str, byte b) {
        this.a = b;
        this.b = gk5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                om4 om4Var = gk5Var.b;
                mm4 e = om4Var.e(str);
                if (e != null && e.l != 1) {
                    int currentTime = ConnectionsManager.getInstance(om4Var.a).getCurrentTime();
                    e.l = 0;
                    e.k = 0;
                    e.n = null;
                    e.h = false;
                    e.i = currentTime;
                    e.j = currentTime;
                    om4Var.k(false);
                    om4Var.h();
                    om4Var.j();
                    break;
                }
                break;
            case 1:
                gk5Var.o0(str);
                break;
            default:
                gk5Var.l0(str);
                break;
        }
    }
}
