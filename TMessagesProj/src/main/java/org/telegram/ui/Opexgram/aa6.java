package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Objects;

public final class aa6 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ da6 h;

    public aa6(da6 da6Var, int i) {
        this.h = da6Var;
        this.a = i;
    }

    public final void a() {
        da6 da6Var = this.h;
        cc6 cc6Var = da6Var.f;
        xr1 xr1Var = da6Var.a;
        if (!xr1Var.isPlaying()) {
            if (this.f) {
                cc6Var.g(2);
            }
            this.f = false;
            return;
        }
        kg6 q0 = xr1Var.q0();
        Object l = q0.p() ? null : q0.l(xr1Var.s());
        int d0 = xr1Var.d0();
        int D = xr1Var.D();
        long currentPosition = xr1Var.getCurrentPosition();
        if (l != null && d0 == -1) {
            currentPosition -= et6.i0(q0.g(l, da6Var.e).e);
        }
        da6Var.d.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && d0 == this.c && D == this.d && currentPosition == this.e) {
            if (elapsedRealtime - this.g >= i) {
                da6Var.c.a.l1(new gr1(2, new ea6(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = elapsedRealtime;
        this.b = l;
        this.c = d0;
        this.d = D;
        this.e = currentPosition;
        cc6Var.g(2);
        cc6Var.a.sendEmptyMessageDelayed(2, i);
    }
}
