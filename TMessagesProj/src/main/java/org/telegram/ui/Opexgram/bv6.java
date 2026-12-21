package org.telegram.ui.Opexgram;
import android.os.SystemClock;

public final class bv6 {
    public final ni3 a;
    public final vu6 b;
    public final uu6 c = new uu6();
    public final eh d = new eh();
    public final eh e = new eh();
    public final j33 f;
    public final wu6 g;
    public final cy1 h;
    public long i;
    public long j;
    public long k;
    public uv6 l;
    public long m;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Serializable, long[]] */
    public bv6(ni3 ni3Var, vu6 vu6Var, wu6 wu6Var, cy1 cy1Var) {
        this.a = ni3Var;
        this.b = vu6Var;
        this.g = wu6Var;
        this.h = cy1Var;
        j33 j33Var = new j33();
        j33Var.a = 0;
        j33Var.b = -1;
        j33Var.c = 0;
        j33Var.e = new long[16];
        j33Var.d = 15;
        this.f = j33Var;
        this.i = -9223372036854775807L;
        this.l = uv6.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final ni3 ni3Var = this.a;
        se1 se1Var = (se1) ni3Var.c;
        while (true) {
            j33 j33Var = this.f;
            int i = j33Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                bq2.h();
                return;
            }
            long j3 = ((long[]) j33Var.e)[j33Var.a];
            Long l = (Long) this.e.h(j3);
            vu6 vu6Var = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                vu6Var.e(2);
            }
            cy1 cy1Var = this.h;
            cy1Var.b(1000 * j3);
            long j4 = this.m;
            long a = cy1Var.a();
            long j5 = cy1Var.h;
            vu6 vu6Var2 = this.b;
            uu6 uu6Var = this.c;
            int a2 = vu6Var2.a(j3, j, j2, j4, false, false, a, j5, uu6Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(j3, uu6Var.a);
            }
            if (a2 == 0 || a2 == 1) {
                this.j = j3;
                final byte b = 0;
                boolean z = a2 == 0;
                long h = j33Var.h();
                uv6 uv6Var = (uv6) this.d.h(h);
                if (uv6Var != null && !uv6Var.equals(uv6.d) && !uv6Var.equals(this.l)) {
                    this.l = uv6Var;
                    s02 s02Var = new s02();
                    s02Var.z = uv6Var.a;
                    s02Var.A = uv6Var.b;
                    s02Var.s = ev3.n("video/raw");
                    ni3Var.b = new t02(s02Var);
                    se1Var.j.execute(new i51(ni3Var, uv6Var, (byte) 10));
                }
                long nanoTime = z ? System.nanoTime() : uu6Var.b;
                r13 = vu6Var.f == 3 ? (byte) 0 : (byte) 1;
                vu6Var.f = 3;
                ((ac6) vu6Var.l).getClass();
                vu6Var.h = et6.T(SystemClock.elapsedRealtime());
                if (r13 != 0 && se1Var.f != null) {
                    se1Var.j.execute(new Runnable() { // from class: re1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            ni3 ni3Var2 = ni3Var;
                            switch (b2) {
                                case 0:
                                    ((se1) ni3Var2.c).i.onFirstFrameRendered();
                                    break;
                                default:
                                    ((se1) ni3Var2.c).i.d();
                                    break;
                            }
                        }
                    });
                }
                t02 t02Var = (t02) ni3Var.b;
                se1Var.k.onVideoFrameAboutToBeRendered(h, nanoTime, t02Var == null ? new t02(new s02()) : t02Var, null);
                d93 d93Var = (d93) se1Var.d.remove();
                d93Var.d.renderOutputBufferV21(d93Var.a, d93Var.b, d93Var.c, nanoTime);
            } else if (a2 == 2 || a2 == 3) {
                this.j = j3;
                j33Var.h();
                se1Var.j.execute(new Runnable() { // from class: re1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r2;
                        ni3 ni3Var2 = ni3Var;
                        switch (b2) {
                            case 0:
                                ((se1) ni3Var2.c).i.onFirstFrameRendered();
                                break;
                            default:
                                ((se1) ni3Var2.c).i.d();
                                break;
                        }
                    }
                });
                d93 d93Var2 = (d93) se1Var.d.remove();
                d93Var2.d.dropOutputBuffer(d93Var2.a, d93Var2.b, d93Var2.c);
            } else {
                if (a2 != 4) {
                    if (a2 == 5) {
                        return;
                    }
                    le6.f(String.valueOf(a2));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
