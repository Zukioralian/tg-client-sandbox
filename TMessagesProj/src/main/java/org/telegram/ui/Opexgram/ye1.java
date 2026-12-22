package org.telegram.ui.Opexgram;

public final class ye1 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final j53 c;

    public ye1(Runnable runnable, j53 j53Var, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j53 j53Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                    return;
                } catch (Exception e) {
                    ((ef1) j53Var.b).l(e);
                    throw e;
                }
            case 1:
                try {
                    runnable.run();
                    return;
                } catch (Exception e2) {
                    ((ef1) j53Var.b).l(e2);
                    return;
                }
            default:
                ef1 ef1Var = (ef1) j53Var.b;
                try {
                    runnable.run();
                    ef1Var.k((Object) null);
                    return;
                } catch (Exception e3) {
                    ef1Var.l(e3);
                    return;
                }
        }
    }
}
