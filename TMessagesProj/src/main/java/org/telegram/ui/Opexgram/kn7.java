package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class kn7 {
    public static final y03 i = new y03("SessionTransController", null);
    public final ra0 a;
    public or5 f;
    public a80 g;
    public sr5 h;
    public final Set b = Collections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final ya5 c = new ya5(Looper.getMainLooper(), (byte) 3);
    public final vm7 d = new vm7(this, (byte) 0);

    public kn7(ra0 ra0Var) {
        this.a = ra0Var;
    }

    public final sb5 a() {
        or5 or5Var = this.f;
        y03 y03Var = i;
        if (or5Var == null) {
            y03Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        sa0 c = or5Var.c();
        if (c == null) {
            y03Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        vy8.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        a80 a80Var = this.g;
        if (a80Var != null) {
            a80Var.d = true;
            c80 c80Var = a80Var.b;
            if (c80Var != null && c80Var.b.cancel(true)) {
                a80Var.a = null;
                a80Var.b = null;
                a80Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            sw8 sw8Var = (sw8) it.next();
            byte b = this.e;
            switch (sw8Var.a) {
                case 0:
                    x19.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    x19 x19Var = (x19) sw8Var.b;
                    x19Var.c();
                    sd9 b2 = x19Var.c.b(x19Var.g);
                    gd9 m = hd9.m(b2.d());
                    m.c();
                    hd9.v((hd9) m.b, b);
                    m.c();
                    hd9.w((hd9) m.b, i2);
                    b2.e((hd9) m.a());
                    x19Var.a.a((ud9) b2.a(), 232);
                    x19Var.i = false;
                    break;
                default:
                    uq7 uq7Var = new uq7(11);
                    uq7Var.b = Integer.valueOf(i2);
                    wv0 wv0Var = (wv0) sw8Var.b;
                    uq7Var.c = Boolean.valueOf(((dg7) wv0Var.b).c == 2);
                    wv0.r(wv0Var, new xr9(uq7Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        this.c.removeCallbacks(this.d);
        this.e = (byte) 0;
        this.h = null;
    }
}
