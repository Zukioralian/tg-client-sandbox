package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.Objects;

public final class ba6 {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ da6 g;

    public ba6(da6 da6Var, int i) {
        this.g = da6Var;
        this.a = i;
    }

    public final void a() {
        long duration;
        da6 da6Var = this.g;
        hg6 hg6Var = da6Var.e;
        cc6 cc6Var = da6Var.f;
        xr1 xr1Var = da6Var.a;
        kg6 q0 = xr1Var.q0();
        Object l = q0.p() ? null : q0.l(xr1Var.s());
        int d0 = xr1Var.d0();
        int D = xr1Var.D();
        long currentPosition = xr1Var.getCurrentPosition();
        if (l == null || d0 != -1) {
            duration = d0 != -1 ? xr1Var.getDuration() : -9223372036854775807L;
        } else {
            q0.g(l, hg6Var);
            currentPosition -= et6.i0(hg6Var.e);
            duration = et6.i0(hg6Var.d);
        }
        boolean isPlaying = xr1Var.isPlaying();
        if (!isPlaying || duration == -9223372036854775807L || currentPosition < duration) {
            cc6Var.g(3);
            if (isPlaying && duration != -9223372036854775807L) {
                cc6Var.a.sendEmptyMessageDelayed(3, (int) Math.ceil((duration - currentPosition) / xr1Var.getPlaybackParameters().a));
            }
            this.e = false;
            return;
        }
        da6Var.d.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(l, this.b) && d0 == this.c && D == this.d) {
            if (elapsedRealtime - this.f >= i) {
                da6Var.c.a.l1(new gr1(2, new ea6(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = elapsedRealtime;
        this.b = l;
        this.c = d0;
        this.d = D;
        cc6Var.g(3);
        cc6Var.a.sendEmptyMessageDelayed(3, i);
    }
}
