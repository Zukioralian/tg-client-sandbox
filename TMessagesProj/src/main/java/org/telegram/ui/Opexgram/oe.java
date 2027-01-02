package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

public final class oe implements Choreographer.FrameCallback {
    public final /* synthetic */ di a;

    public oe(di diVar) {
        this.a = diVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i;
        gy5 gy5Var;
        float f;
        pe peVar = (pe) ((w72) this.a.b).b;
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = peVar.b;
        long uptimeMillis2 = SystemClock.uptimeMillis();
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            im1 im1Var = (im1) arrayList.get(i2);
            if (im1Var != null) {
                nv5 nv5Var = peVar.a;
                Long l = (Long) nv5Var.get(im1Var);
                if (l != null) {
                    if (l.longValue() < uptimeMillis2) {
                        nv5Var.remove(im1Var);
                    }
                }
                long j2 = im1Var.i;
                if (j2 == 0) {
                    im1Var.i = uptimeMillis;
                    im1Var.f(im1Var.b);
                } else {
                    long j3 = uptimeMillis - j2;
                    im1Var.i = uptimeMillis;
                    gy5 gy5Var2 = (gy5) im1Var;
                    float f2 = gy5Var2.v;
                    hy5 hy5Var = gy5Var2.u;
                    i = i2;
                    if (f2 != Float.MAX_VALUE) {
                        double d = hy5Var.i;
                        long j4 = j3 / 2;
                        fm1 c = hy5Var.c(gy5Var2.b, gy5Var2.a, j4);
                        hy5 hy5Var2 = gy5Var2.u;
                        hy5Var2.i = gy5Var2.v;
                        gy5Var2.v = Float.MAX_VALUE;
                        fm1 c2 = hy5Var2.c(c.a, c.b, j4);
                        f = c2.a;
                        gy5Var2.b = f;
                        gy5Var2.a = c2.b;
                        gy5Var = gy5Var2;
                    } else {
                        gy5Var = gy5Var2;
                        fm1 c3 = hy5Var.c(gy5Var2.b, gy5Var2.a, j3);
                        float f3 = c3.a;
                        gy5Var.b = f3;
                        gy5Var.a = c3.b;
                        f = f3;
                    }
                    float max = Math.max(f, gy5Var.h);
                    gy5Var.b = max;
                    float r7 = Math.min(max, gy5Var.g);
                    gy5Var.b = r7;
                    float f4 = gy5Var.a;
                    hy5 hy5Var3 = gy5Var.u;
                    if (Math.abs(f4) >= hy5Var3.e || Math.abs(r7 - ((float) hy5Var3.i)) >= hy5Var3.d) {
                        z = false;
                    } else {
                        gy5Var.b = (float) gy5Var.u.i;
                        gy5Var.a = 0.0f;
                    }
                    float min = Math.min(im1Var.b, im1Var.g);
                    im1Var.b = min;
                    float max2 = Math.max(min, im1Var.h);
                    im1Var.b = max2;
                    im1Var.f(max2);
                    if (z) {
                        im1Var.d(false);
                    }
                    i2 = i + 1;
                }
            }
            i = i2;
            i2 = i + 1;
        }
        if (peVar.e) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
            peVar.e = false;
        }
        if (arrayList.size() > 0) {
            di diVar = peVar.d;
            if (diVar == null) {
                diVar = new di(peVar.c);
                peVar.d = diVar;
            }
            ((Choreographer) diVar.c).postFrameCallback((oe) diVar.d);
        }
    }
}
