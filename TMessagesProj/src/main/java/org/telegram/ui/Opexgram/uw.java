package org.telegram.ui.Opexgram;

public final class uw implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx b;

    public /* synthetic */ uw(dx dxVar, byte b) {
        this.a = b;
        this.b = dxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dx dxVar = this.b;
        switch (b) {
            case 0:
                px pxVar = dxVar.b;
                cw7 cw7Var = pxVar.c;
                if (cw7Var == null) {
                    cw7Var = new mx();
                    pxVar.c = cw7Var;
                }
                cw7Var.onAuthenticationFailed();
                break;
            default:
                dxVar.b.u = false;
                break;
        }
    }
}
