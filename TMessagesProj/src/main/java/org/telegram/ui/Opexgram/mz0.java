package org.telegram.ui.Opexgram;

public final /* synthetic */ class mz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi3 b;
    public final /* synthetic */ rh3 c;

    public /* synthetic */ mz0(wi3 wi3Var, rh3 rh3Var, byte b) {
        this.a = b;
        this.b = wi3Var;
        this.c = rh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 27;
        rh3 rh3Var = this.c;
        wi3 wi3Var = this.b;
        switch (b) {
            case 0:
                if (!wi3Var.i()) {
                    if (wi3Var.x) {
                        if (!wi3.j(rh3Var)) {
                            if (wi3Var.h(rh3Var)) {
                                wi3Var.x = false;
                            }
                        }
                    }
                    wi3Var.e.getClass();
                    break;
                }
                break;
            case 1:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 1, rk3.v(new wb3(b2)));
                break;
            case 2:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 9, rk3.v(new gk3((byte) 2)));
                break;
            case 3:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 7, rk3.v(new wb3((byte) 29)));
                break;
            case 4:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 12, rk3.v(new gk3((byte) 1)));
                break;
            case 5:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 11, rk3.v(new wb3((byte) 28)));
                break;
            case 6:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 3, rk3.v(new gk3((byte) 3)));
                break;
            case 7:
                wi3Var.g.q(rh3Var, Integer.MIN_VALUE, 1, rk3.v(new wb3(b2)));
                break;
            case 8:
                wi3Var.g.o(rh3Var, Integer.MIN_VALUE);
                break;
            default:
                wi3Var.g.o(rh3Var, Integer.MIN_VALUE);
                break;
        }
    }
}
