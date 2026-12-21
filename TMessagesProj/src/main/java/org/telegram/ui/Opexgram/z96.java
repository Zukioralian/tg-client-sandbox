package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Objects;

public final class z96 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ da6 i;

    public z96(da6 da6Var, int i) {
        this.i = da6Var;
        this.a = i;
    }

    public final void a() {
        Object obj;
        da6 da6Var = this.i;
        cc6 cc6Var = da6Var.f;
        xr1 xr1Var = da6Var.a;
        if (xr1Var.g() != 2 || !xr1Var.k() || xr1Var.n0() != 0) {
            if (this.g) {
                cc6Var.g(1);
            }
            this.g = false;
            return;
        }
        kg6 q0 = xr1Var.q0();
        Object l = q0.p() ? null : q0.l(xr1Var.s());
        int d0 = xr1Var.d0();
        int D = xr1Var.D();
        long U = xr1Var.U();
        long max = Math.max(0L, xr1Var.f() - Math.max(0L, U - xr1Var.getCurrentPosition()));
        if (l != null && d0 == -1) {
            U -= et6.i0(q0.g(l, da6Var.e).e);
        }
        da6Var.d.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.g;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && d0 == this.c && D == this.d) {
            obj = l;
            if (U == this.e && max == this.f) {
                if (elapsedRealtime - this.h >= i) {
                    da6Var.c.a.l1(new gr1(2, new ea6(1, i), 1003));
                    return;
                }
                return;
            }
        } else {
            obj = l;
        }
        this.g = true;
        this.h = elapsedRealtime;
        this.b = obj;
        this.c = d0;
        this.d = D;
        this.e = U;
        this.f = max;
        cc6Var.g(1);
        cc6Var.a.sendEmptyMessageDelayed(1, i);
    }
}
