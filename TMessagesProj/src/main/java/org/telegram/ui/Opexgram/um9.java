package org.telegram.ui.Opexgram;

public final class um9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti8 b;
    public final /* synthetic */ ve7 c;

    public /* synthetic */ um9(ve7 ve7Var, ti8 ti8Var, byte b) {
        this.a = b;
        this.c = ve7Var;
        this.b = ti8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti8 ti8Var = this.b;
        ve7 ve7Var = this.c;
        switch (b) {
            case 0:
                ve7Var.c.onPeerConnected(ti8Var);
                break;
            default:
                ve7Var.c.onPeerDisconnected(ti8Var);
                break;
        }
    }
}
