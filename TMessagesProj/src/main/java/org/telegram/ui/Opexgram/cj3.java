package org.telegram.ui.Opexgram;

public final /* synthetic */ class cj3 implements oj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cj3(pj3 pj3Var, int i, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = i;
    }

    @Override // oj3
    public final void a(rh3 rh3Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                ky4 ky4Var = wi3Var.t;
                int i3 = yt2.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        ak7.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                ky4Var.g0(i);
                break;
            default:
                wi3 wi3Var2 = pj3Var.i;
                wi3Var2.t();
                ky4 ky4Var2 = wi3Var2.t;
                int i4 = yt2.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        bq2.j(rq5.o(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                ky4Var2.n(z);
                break;
        }
    }
}
