package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

public final class px4 implements tv6 {
    public sj2 a;
    public t02 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ tx4 f;

    public px4(tx4 tx4Var, Context context) {
        this.f = tx4Var;
        et6.O(context);
        qj2 qj2Var = sj2.b;
        this.a = gb5.e;
        this.e = tx4.q;
    }

    @Override // tv6
    public final Surface a() {
        wy8.p(false);
        throw null;
    }

    @Override // tv6
    public final void b(float f) {
        tx4 tx4Var = this.f;
        tx4Var.i.c(f);
        tx4Var.e.b(f);
    }

    @Override // tv6
    public final void c(Surface surface, ew5 ew5Var) {
        tx4 tx4Var = this.f;
        Pair pair = tx4Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((ew5) tx4Var.l.second).equals(ew5Var)) {
            return;
        }
        tx4Var.l = Pair.create(surface, ew5Var);
        int i = ew5Var.a;
    }

    @Override // tv6
    public final void d() {
        tx4 tx4Var = this.f;
        if (tx4Var.d) {
            tx4Var.e.d();
        }
    }

    @Override // tv6
    public final void e() {
        tx4 tx4Var = this.f;
        if (tx4Var.d) {
            tx4Var.e.e();
        }
    }

    @Override // tv6
    public final void f(long j) {
        this.c = j;
    }

    @Override // tv6
    public final void g() {
        tx4 tx4Var = this.f;
        if (tx4Var.o >= -9223372036854775807L) {
            tx4Var.e.g();
        }
    }

    @Override // tv6
    public final void h(int i) {
        this.f.e.h(i);
    }

    @Override // tv6
    public final void i() {
        int i = ew5.c.a;
        this.f.l = null;
    }

    @Override // tv6
    public final boolean isEnded() {
        return false;
    }

    @Override // tv6
    public final boolean j(long j, d93 d93Var) {
        int i;
        wy8.p(false);
        long j2 = j + this.c;
        tx4 tx4Var = this.f;
        wu6 wu6Var = tx4Var.i;
        long anchor = wu6Var.a;
        long j3 = anchor == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - anchor) * wu6Var.c) + wu6Var.b);
        if (j3 != -9223372036854775807L) {
            long j4 = tx4Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                d93Var.d.dropOutputBuffer(d93Var.a, d93Var.b, d93Var.c);
                return true;
            }
        }
        int i2 = tx4Var.p;
        if (i2 == -1 || i2 != 0) {
            return false;
        }
        throw null;
    }

    @Override // tv6
    public final boolean k(t02 t02Var) {
        try {
        tx4 tx4Var = this.f;
        boolean z = true;
        wy8.p(tx4Var.n == 0);
        xv0 xv0Var = t02Var.L;
        if (xv0Var == null || !xv0Var.d()) {
            xv0Var = xv0.h;
        }
        int i = xv0Var.c;
        if (i == 7) {
            try { if (false) OpexgramThrow.declare(q72.class);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && qo8.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        qu0 qu0Var = tx4Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        tx4Var.k = ((ac6) qu0Var).a(myLooper, null);
                        tx4Var.b.a();
                        throw null;
                    }
                }
            } catch (q72 e) {
                throw new sv6(e, t02Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !qo8.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = qo8.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            ak7.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            xv0 xv0Var2 = xv0.h;
        } else if (i == 2 || i == 10) {
            xv0 xv0Var3 = xv0.h;
        }
        qu0 qu0Var2 = tx4Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        tx4Var.k = ((ac6) qu0Var2).a(myLooper2, null);
        tx4Var.b.a();
        throw null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // tv6
    public final void l(boolean z) {
        eh ehVar;
        tx4 tx4Var = this.f;
        se1 se1Var = tx4Var.e;
        if (tx4Var.n == 1) {
            tx4Var.m++;
            se1Var.l(z);
            while (true) {
                int l = tx4Var.j.l();
                ehVar = tx4Var.j;
                if (l <= 1) {
                    break;
                } else {
                    ehVar.g();
                }
            }
            if (ehVar.l() == 1) {
                ((sx4) tx4Var.j.g()).getClass();
                throw null;
            }
            tx4Var.o = -9223372036854775807L;
            cc6 cc6Var = tx4Var.k;
            cc6Var.getClass();
            cc6Var.e(new as4(tx4Var, (byte) 12));
        }
    }

    @Override // tv6
    public final void m(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = sj2.q(list);
        t02 t02Var = this.b;
        if (t02Var == null) {
            return;
        }
        s02 a = t02Var.a();
        xv0 xv0Var = t02Var.L;
        if (xv0Var == null || !xv0Var.d()) {
            xv0Var = xv0.h;
        }
        a.K = xv0Var;
        new t02(a);
        throw null;
    }

    @Override // tv6
    public final void n(j53 j53Var) {
        this.e = uj1.a;
    }

    @Override // tv6
    public final void o(boolean z) {
        tx4 tx4Var = this.f;
        if (tx4Var.d) {
            tx4Var.e.o(z);
        }
    }

    @Override // tv6
    public final boolean p(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // tv6
    public final void q(int i, t02 t02Var, long j, int i2, List list) {
        wy8.p(false);
        this.a = sj2.q(list);
        this.b = t02Var;
        s02 a = t02Var.a();
        xv0 xv0Var = t02Var.L;
        if (xv0Var == null || !xv0Var.d()) {
            xv0Var = xv0.h;
        }
        a.K = xv0Var;
        new t02(a);
        throw null;
    }

    @Override // tv6
    public final void r(su6 su6Var) {
        this.f.e.k = su6Var;
    }

    @Override // tv6
    public final void release() {
        tx4 tx4Var = this.f;
        if (tx4Var.n == 2) {
            return;
        }
        cc6 cc6Var = tx4Var.k;
        if (cc6Var != null) {
            cc6Var.f();
        }
        tx4Var.l = null;
        tx4Var.n = (byte) 2;
    }

    @Override // tv6
    public final void render(long j, long j2) {
        this.f.e.render(j + this.c, j2);
    }

    @Override // tv6
    public final boolean t() {
        return false;
    }

    @Override // tv6
    public final void u() {
        tx4 tx4Var = this.f;
        if (tx4Var.j.l() == 0) {
            tx4Var.e.u();
            return;
        }
        eh ehVar = new eh();
        if (tx4Var.j.l() <= 0) {
            tx4Var.j = ehVar;
        } else {
            ((sx4) tx4Var.j.g()).getClass();
            throw null;
        }
    }

    @Override // tv6
    public final void s() {
    }
}
