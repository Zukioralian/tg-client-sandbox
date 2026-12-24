package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

public final /* synthetic */ class jm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jm4(lm4 lm4Var, int i, byte b) {
        this.a = b;
        this.b = lm4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lm4 lm4Var = this.b;
        switch (b) {
            case 0:
                xl4.h();
                if (xl4.h != (i != 0)) {
                    int[] iArr = xl4.k;
                    xl4.h();
                    boolean z = i == 1;
                    boolean z2 = xl4.h;
                    if (z2 != z) {
                        int l = xl4.l(z2 ? 1 : 0);
                        int l2 = xl4.l(z ? 1 : 0);
                        xl4.h = z;
                        float f = l;
                        xl4.i = Math.round((xl4.i * l2) / f);
                        for (int i2 = 0; i2 < 6; i2++) {
                            iArr[i2] = Math.round((iArr[i2] * l2) / f);
                        }
                        xl4.i = xl4.e(xl4.i);
                        SharedPreferences.Editor g = xl4.g();
                        g.putInt("mode", xl4.h ? 1 : 0);
                        g.putInt("global", xl4.i);
                        for (int i3 = 0; i3 < 6; i3++) {
                            iArr[i3] = xl4.e(iArr[i3]);
                            g.putInt("cat_value_" + i3, iArr[i3]);
                        }
                        xl4.d();
                    }
                    lm4Var.i();
                    lm4Var.h();
                }
                break;
            default:
                xl4.r(i);
                lm4Var.i();
                break;
        }
    }
}
