package org.telegram.ui.Opexgram;

public final /* synthetic */ class zg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah3 b;

    public /* synthetic */ zg3(ah3 ah3Var, byte b) {
        this.a = b;
        this.b = ah3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
