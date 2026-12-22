package org.telegram.ui.Opexgram;

public final /* synthetic */ class af1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf1 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ j53 d;

    public /* synthetic */ af1(cf1 cf1Var, Runnable runnable, j53 j53Var, byte b) {
        this.a = b;
        this.b = cf1Var;
        this.c = runnable;
        this.d = j53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final j53 j53Var = this.d;
        final Runnable runnable = this.c;
        cf1 cf1Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cf1Var.a.execute(new Runnable() { // from class: ye1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        j53 j53Var2 = j53Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ef1) j53Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ef1) j53Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ef1 ef1Var = (ef1) j53Var2.b;
                                try {
                                    runnable2.run();
                                    ef1Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ef1Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                cf1Var.a.execute(new Runnable() { // from class: ye1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        j53 j53Var2 = j53Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ef1) j53Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ef1) j53Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ef1 ef1Var = (ef1) j53Var2.b;
                                try {
                                    runnable2.run();
                                    ef1Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ef1Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                cf1Var.a.execute(new Runnable() { // from class: ye1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        j53 j53Var2 = j53Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((ef1) j53Var2.b).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((ef1) j53Var2.b).l(e2);
                                    return;
                                }
                            default:
                                ef1 ef1Var = (ef1) j53Var2.b;
                                try {
                                    runnable2.run();
                                    ef1Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    ef1Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
