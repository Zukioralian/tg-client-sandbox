package org.telegram.ui.Opexgram;
import android.os.SystemClock;

public final class ca6 {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ da6 e;

    public ca6(da6 da6Var, int i) {
        this.e = da6Var;
        this.a = i;
    }

    public final void a() {
        da6 da6Var = this.e;
        cc6 cc6Var = da6Var.f;
        xr1 xr1Var = da6Var.a;
        int n0 = xr1Var.n0();
        if (!xr1Var.k() || xr1Var.g() == 1 || xr1Var.g() == 4 || n0 == 0 || n0 == 1) {
            if (this.c) {
                cc6Var.g(4);
            }
            this.c = false;
            return;
        }
        da6Var.d.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == n0) {
            if (elapsedRealtime - this.d >= i) {
                da6Var.c.a.l1(new gr1(2, new ea6(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = n0;
        cc6Var.g(4);
        cc6Var.a.sendEmptyMessageDelayed(4, i);
    }
}
