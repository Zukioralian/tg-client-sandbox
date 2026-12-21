package org.telegram.ui.Opexgram;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class ze1 implements df1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf1 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ze1(cf1 cf1Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = cf1Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // df1
    public final ScheduledFuture a(final j53 j53Var) {
        byte b = this.a;
        final Runnable runnable = this.c;
        final cf1 cf1Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                return cf1Var.b.scheduleAtFixedRate(new Runnable() { // from class: af1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        final j53 j53Var2 = j53Var;
                        final Runnable runnable2 = runnable;
                        cf1 cf1Var2 = cf1Var;
                        switch (b3) {
                            case 0:
                                final byte b4 = 0;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b5) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                                final byte b5 = 2;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b52) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                                final byte b6 = 1;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b52) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                }, this.d, this.e, this.f);
            default:
                final byte b3 = 2;
                return cf1Var.b.scheduleWithFixedDelay(new Runnable() { // from class: af1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        final j53 j53Var2 = j53Var;
                        final Runnable runnable2 = runnable;
                        cf1 cf1Var2 = cf1Var;
                        switch (b32) {
                            case 0:
                                final byte b4 = 0;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b52) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                                final byte b5 = 2;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b52) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                                final byte b6 = 1;
                                cf1Var2.a.execute(new Runnable() { // from class: ye1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        j53 j53Var3 = j53Var2;
                                        Runnable runnable3 = runnable2;
                                        switch (b52) {
                                            case 0:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e) {
                                                    ((ef1) j53Var3.b).l(e);
                                                    throw e;
                                                }
                                            case 1:
                                                try {
                                                    runnable3.run();
                                                    return;
                                                } catch (Exception e2) {
                                                    ((ef1) j53Var3.b).l(e2);
                                                    return;
                                                }
                                            default:
                                                ef1 ef1Var = (ef1) j53Var3.b;
                                                try {
                                                    runnable3.run();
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
                }, this.d, this.e, this.f);
        }
    }
}
