package org.telegram.ui.Opexgram;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.view.KeyEvent;
import java.util.Objects;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class wi3 {
    public static final rr5 B = new rr5(1);
    public static final db6 C = n19.a(new mp((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final ti3 c;
    public final si3 d;
    public final do9 e;
    public final Context f;
    public final rk3 g;
    public final pj3 h;
    public final String i;
    public final tr5 j;
    public final th3 k;
    public final Handler l;
    public final xx m;
    public final pi3 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final gb5 r;
    public gy4 s;
    public ky4 t;
    public ui3 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final gb5 y;
    public final gb5 z;

    public wi3(th3 th3Var, Context context, String str, zx4 zx4Var, gb5 gb5Var, gb5 gb5Var2, gb5 gb5Var3, do9 do9Var, Bundle bundle, Bundle bundle2, xx xxVar) {
        ak7.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + et6.a + "]");
        this.k = th3Var;
        this.f = context;
        this.i = str;
        this.y = gb5Var;
        this.z = gb5Var2;
        this.r = gb5Var3;
        this.e = do9Var;
        this.A = bundle2;
        this.m = xxVar;
        this.p = true;
        this.q = true;
        rk3 rk3Var = new rk3(this);
        this.g = rk3Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper t0 = zx4Var.t0();
        Handler handler = new Handler(t0);
        this.l = handler;
        this.s = gy4.H;
        this.c = new ti3(this, t0);
        this.d = new si3(this, t0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        pj3 pj3Var = new pj3(this, build, handler, bundle, gb5Var, gb5Var2, ph3.f, ph3.h, bundle2);
        this.h = pj3Var;
        this.j = new tr5(Process.myUid(), context.getPackageName(), rk3Var, bundle, ((di3) pj3Var.o.b).c.b);
        ky4 ky4Var = new ky4(zx4Var);
        this.t = ky4Var;
        et6.X(handler, new s23((Object) this, (Object) ky4Var, (byte) 17));
        this.w = (short) 3000;
        this.n = new pi3(this, (byte) 1);
        et6.X(handler, new pi3(this, (byte) 2));
    }

    public static boolean j(rh3 rh3Var) {
        return rh3Var != null && Objects.equals(rh3Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        mz0 mz0Var;
        wi3 wi3Var;
        rh3 e = this.k.a.e();
        if (e == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        byte b = 1;
        if (keyCode != 79) {
            if (keyCode == 126) {
                mz0Var = new mz0(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case 85:
                                break;
                            case 86:
                                mz0Var = new mz0(this, e, (byte) 6);
                                break;
                            case 87:
                                break;
                            case 88:
                                break;
                            case 89:
                                mz0Var = new mz0(this, e, (byte) 5);
                                break;
                            case 90:
                                mz0Var = new mz0(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    mz0Var = new mz0(this, e, (byte) 3);
                }
                mz0Var = new mz0(this, e, (byte) 2);
            } else {
                mz0Var = new mz0(this, e, b);
            }
            if (z2) {
                hr2 hr2Var = new hr2(new lr5("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    wi3Var = this;
                    et6.X(handler, new g33((Object) wi3Var, (Object) new zd5(), (Object) e, (Object) hr2Var, (byte) 9));
                    mz0Var.run();
                    wi3Var.g.b.w(e);
                    return true;
                }
                b(e, hr2Var);
            }
            wi3Var = this;
            mz0Var.run();
            wi3Var.g.b.w(e);
            return true;
        }
        t();
        mz0Var = this.t.k() ? new mz0(this, e, (byte) 7) : new mz0(this, e, (byte) 8);
        if (z2) {
        }
        wi3Var = this;
        mz0Var.run();
        wi3Var.g.b.w(e);
        return true;
    }

    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public final hx2 b(rh3 rh3Var, hr2 hr2Var) {
        int i;
        hx2 hx2Var;
        rk3 rk3Var = this.g;
        try {
            v30 E = rk3Var.b.E(rh3Var);
            if (E != null) {
                br5 a = E.a(B);
                i = a.l;
                hx2Var = a;
            } else {
                if (!g(rh3Var)) {
                    return lo8.c(new rr5(-100));
                }
                i = 0;
                hx2Var = lo8.c(new rr5(0));
            }
            qh3 qh3Var = rh3Var.e;
            if (qh3Var != null) {
                lr5 lr5Var = (lr5) hr2Var.b;
                Bundle bundle = Bundle.EMPTY;
                qh3Var.a(i, lr5Var);
            }
            return hx2Var;
        } catch (Exception e) {
            if (e instanceof DeadObjectException) {
                rk3Var.b.S(rh3Var);
                return lo8.c(new rr5(-100));
            }
            if (e instanceof RemoteException) {
                ak7.g("MediaSessionImpl", "Exception in " + rh3Var, e);
                return lo8.c(new rr5(-1));
            }
            wi3.<RuntimeException>throwUnchecked(e);
            return null;
        }
    }

    public final void c(rh3 rh3Var, vi3 vi3Var) {
        int i;
        rk3 rk3Var = this.g;
        try {
            v30 E = rk3Var.b.E(rh3Var);
            if (E != null) {
                i = E.b();
            } else if (!g(rh3Var)) {
                return;
            } else {
                i = 0;
            }
            qh3 qh3Var = rh3Var.e;
            if (qh3Var != null) {
                vi3Var.a(qh3Var, i);
            }
        } catch (Exception e) {
            if (e instanceof DeadObjectException) {
                rk3Var.b.S(rh3Var);
            } else if (e instanceof RemoteException) {
                ak7.g("MediaSessionImpl", "Exception in " + rh3Var, e);
            } else {
                wi3.<RuntimeException>throwUnchecked(e);
            }
        }
    }

    public final void d(vi3 vi3Var) {
        sj2 z = this.g.b.z();
        for (int i = 0; i < z.size(); i++) {
            c((rh3) z.get(i), vi3Var);
        }
        try {
            vi3Var.a(this.h.k, 0);
        } catch (Exception e) {
            if (e instanceof RemoteException) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            } else {
                wi3.<RuntimeException>throwUnchecked(e);
            }
        }
    }

    public final rh3 e() {
        t();
        sj2 z = this.g.b.z();
        for (int i = 0; i < z.size(); i++) {
            rh3 rh3Var = (rh3) z.get(i);
            if (h(rh3Var)) {
                return rh3Var;
            }
        }
        return null;
    }

    public final void f(vx4 vx4Var) {
        this.c.a(false, false);
        d(new hr2(vx4Var, (byte) 15));
        try {
            nj3 nj3Var = this.h.k;
            tf1 tf1Var = this.s.s;
            nj3Var.j();
        } catch (Exception e) {
            if (e instanceof RemoteException) {
                ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
            } else {
                wi3.<RuntimeException>throwUnchecked(e);
            }
        }
    }

    public final boolean g(rh3 rh3Var) {
        return this.g.b.K(rh3Var) || this.h.f.K(rh3Var);
    }

    public final boolean h(rh3 rh3Var) {
        return Objects.equals(rh3Var.a.a.a, this.f.getPackageName()) && rh3Var.b != 0 && new Bundle(rh3Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final hx2 k(rh3 rh3Var, gb5 gb5Var) {
        q(rh3Var);
        this.e.getClass();
        return do9.n(gb5Var);
    }

    public final hx2 l(rh3 rh3Var) {
        mr5 mr5Var;
        vx4 vx4Var;
        sj2 q;
        sj2 sj2Var;
        if (this.x && j(rh3Var)) {
            pj3 pj3Var = this.h;
            pj3Var.getClass();
            mr5 mr5Var2 = mr5.b;
            vx4 vx4Var2 = vx4.b;
            mr5 mr5Var3 = pj3Var.y;
            mr5Var3.getClass();
            vx4 vx4Var3 = pj3Var.z;
            vx4Var3.getClass();
            if (pj3Var.x.isEmpty()) {
                sj2 sj2Var2 = pj3Var.w;
                q = sj2Var2 == null ? null : sj2.q(sj2Var2);
                sj2Var = null;
            } else {
                sj2 sj2Var3 = pj3Var.x;
                sj2Var = sj2Var3 == null ? null : sj2.q(sj2Var3);
                q = null;
            }
            return lo8.c(new ph3(mr5Var3, vx4Var3, q, sj2Var, null));
        }
        this.e.getClass();
        Object obj = th3.c;
        th3 th3Var = this.k;
        ph3 ph3Var = th3Var.b;
        if (ph3Var == null) {
            Bundle o = xu0.o("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            mr5 mr5Var4 = mr5.b;
            vx4 vx4Var4 = vx4.b;
            mr5 mr5Var5 = mr5.b;
            mr5Var5.getClass();
            vx4 vx4Var5 = vx4.b;
            vx4Var5.getClass();
            ph3 ph3Var2 = new ph3(mr5Var5, vx4Var5, null, null, o);
            th3Var.b = ph3Var2;
            ph3Var = ph3Var2;
        }
        Bundle bundle = ph3Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(rh3Var, ph3Var);
            return lo8.c(ph3Var);
        }
        if (rh3Var.d) {
            mr5Var = ph3.f;
            vx4Var = ph3.h;
        } else {
            mr5Var = ph3.g;
            vx4Var = ph3.i;
        }
        return et6.h0(lo8.c(new ph3(mr5Var, vx4Var, null, null, null)), new os2(this, rh3Var, (byte) 19));
    }

    public final hj2 m(rh3 rh3Var) {
        q(rh3Var);
        this.e.getClass();
        return lo8.c(new rr5(-6));
    }

    public final void n(rh3 rh3Var) {
        q(rh3Var);
        this.e.getClass();
    }

    public final gs5 o(rh3 rh3Var, gb5 gb5Var, final int i, final long j) {
        q(rh3Var);
        this.e.getClass();
        return et6.h0(do9.n(gb5Var), new vk() { // from class: oh3
            public final hx2 apply(Object obj) {
                return lo8.c(new sh3(j, i, (List) obj));
            }
        });
    }

    public final void p() {
        boolean z;
        ak7.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + et6.a + "] [" + ae3.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            si3 si3Var = this.d;
            mc3 mc3Var = si3Var.a;
            if (mc3Var != null) {
                si3Var.removeCallbacks(mc3Var);
                si3Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                if (this.l.getLooper().getThread().isAlive()) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    et6.X(this.l, new mc3((Object) this, (Object) atomicBoolean, (Object) countDownLatch, (byte) 3));
                    z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                } else {
                    z = false;
                }
            } catch (Exception e) {
                ak7.g("MediaSessionImpl", "Exception thrown while closing", e);
                z = false;
            }
            if (!z && atomicBoolean.compareAndSet(false, true)) {
                try {
                    this.h.M();
                    this.g.r();
                    return;
                } catch (RuntimeException e2) {
                    ak7.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                    return;
                }
            }
        }
    }

    public final rh3 q(rh3 rh3Var) {
        rh3 e;
        return (this.x && j(rh3Var) && (e = e()) != null) ? e : rh3Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        pi3 pi3Var = this.n;
        handler.removeCallbacks(pi3Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.isPlaying() || this.t.isLoading()) {
            handler.postDelayed(pi3Var, j);
        }
    }

    public final void s(rh3 rh3Var, ph3 ph3Var) {
        if (h(rh3Var)) {
            ph3Var.getClass();
            this.x = true;
            sj2 sj2Var = ph3Var.d;
            th3 th3Var = this.k;
            if (sj2Var == null) {
                wi3 wi3Var = th3Var.a;
                wi3Var.t();
                sj2Var = wi3Var.z;
            }
            boolean isEmpty = sj2Var.isEmpty();
            pj3 pj3Var = this.h;
            if (isEmpty) {
                sj2 sj2Var2 = ph3Var.c;
                if (sj2Var2 == null) {
                    wi3 wi3Var2 = th3Var.a;
                    wi3Var2.t();
                    sj2Var2 = wi3Var2.y;
                }
                pj3Var.w = sj2Var2;
            } else {
                pj3Var.x = sj2Var;
                pj3Var.O();
            }
            mr5 mr5Var = ph3Var.a;
            vx4 vx4Var = ph3Var.b;
            byte b = 0;
            boolean z = pj3Var.z.a(17) != vx4Var.a(17);
            pj3Var.y = mr5Var;
            pj3Var.z = vx4Var;
            if (!pj3Var.x.isEmpty()) {
                pj3Var.O();
            }
            wi3 wi3Var3 = pj3Var.i;
            if (z) {
                wi3Var3.t();
                pj3Var.L(new ij3(pj3Var, wi3Var3.t, b));
            } else {
                wi3Var3.t();
                pj3Var.P(wi3Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        le6.f("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
