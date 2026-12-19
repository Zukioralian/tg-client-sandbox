package org.telegram.ui.Opexgram;

import org.telegram.tgnet.tl.TL_stars;

public final class md4 implements Runnable {
    public final byte a;
    public final od4 b;
    public final TL_stars.StarsTransaction c;
    public final long d;

    public md4(od4 od4Var, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = od4Var;
        this.c = starsTransaction;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.f(this.c, this.d);
                return;
            default:
                this.b.g(this.c, this.d);
                return;
        }
    }
}
