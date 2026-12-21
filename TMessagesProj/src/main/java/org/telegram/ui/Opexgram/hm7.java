package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

public final class hm7 implements ServiceConnection {
    public final zv a;
    public final tm7 b;
    public final tm7 c;
    public final /* synthetic */ yv d;

    public hm7(yv yvVar, zv zvVar) {
        this.d = yvVar;
        bk7 bk7Var = yvVar.B;
        this.b = new tm7(bk7Var);
        this.c = new tm7(bk7Var);
        this.a = zvVar;
    }

    public final Long a(boolean z) {
        if (z) {
            tm7 tm7Var = this.b;
            if (tm7Var.b) {
                long a = tm7Var.a.a();
                if (!tm7Var.b) {
                    le6.f("This stopwatch is already stopped.");
                    return null;
                }
                tm7Var.b = false;
                long j = (a - tm7Var.d) + tm7Var.c;
                tm7Var.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            tm7 tm7Var2 = this.c;
            if (tm7Var2.b) {
                long a2 = tm7Var2.a.a();
                if (tm7Var2.b) {
                    tm7Var2.b = false;
                    long j2 = (a2 - tm7Var2.d) + tm7Var2.c;
                    tm7Var2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                le6.f("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(kw kwVar, int i, String str, boolean z) {
        try {
            gs8 s = zs8.s();
            int i2 = kwVar.a;
            s.b();
            zs8.r((zs8) s.b, i2);
            String str2 = kwVar.c;
            s.b();
            zs8.o((zs8) s.b, str2);
            s.b();
            zs8.q((zs8) s.b, i);
            if (str != null) {
                s.b();
                zs8.n((zs8) s.b, str);
            }
            Long a = a(z);
            yv yvVar = this.d;
            if (!z) {
                jz8 p = uz8.p();
                p.b();
                uz8.n((uz8) p.b, (zs8) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    uz8.o((uz8) p.b, longValue);
                }
                yvVar.h.p((uz8) p.a());
                return;
            }
            p09 r = x09.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                x09.p((x09) r.b, longValue2);
            }
            oq8 u = ar8.u();
            u.c(s);
            u.b();
            ar8.t((ar8) u.b, 6);
            u.d(r);
            yvVar.h((ar8) u.a());
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(kw kwVar) {
        yv yvVar = this.d;
        synchronized (yvVar.a) {
            if (yvVar.b == 3) {
                return;
            }
            try {
                this.a.onBillingSetupFinished(kwVar);
            } catch (Throwable th) {
                kq7.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        kq7.h("BillingClient", "Billing service died.");
        try {
            yv yvVar = this.d;
            boolean q = yv.q(yvVar);
            by5 by5Var = yvVar.h;
            if (q) {
                oq8 u = ar8.u();
                u.b();
                ar8.t((ar8) u.b, 6);
                gs8 s = zs8.s();
                s.b();
                zs8.q((zs8) s.b, 110);
                u.c(s);
                p09 r = x09.r();
                r.c(false);
                r.d();
                u.d(r);
                by5Var.k((ar8) u.a());
            } else {
                by5Var.o(pt8.n());
            }
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
        yv yvVar2 = this.d;
        synchronized (yvVar2.a) {
            if (yvVar2.b == 3 || yvVar2.b == 0) {
                return;
            }
            yvVar2.k(0);
            yvVar2.m();
            try {
                this.a.onBillingServiceDisconnected();
            } catch (Throwable th2) {
                kq7.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uh7 ih7Var;
        kq7.g("BillingClient", "Billing service connected.");
        yv yvVar = this.d;
        synchronized (yvVar.a) {
            if (yvVar.b == 3) {
                return;
            }
            int i = th7.b;
            if (iBinder == null) {
                ih7Var = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                ih7Var = queryLocalInterface instanceof uh7 ? (uh7) queryLocalInterface : new ih7(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            yvVar.i = ih7Var;
            if (yv.f(new yv3(this, (byte) 3), 30000L, new cn2(this, (byte) 28), yvVar.r(), yvVar.e()) == null) {
                kw u = yvVar.u();
                yvVar.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        kq7.h("BillingClient", "Billing service disconnected.");
        try {
            yv yvVar = this.d;
            boolean q = yv.q(yvVar);
            by5 by5Var = yvVar.h;
            if (q) {
                oq8 u = ar8.u();
                u.b();
                ar8.t((ar8) u.b, 6);
                gs8 s = zs8.s();
                s.b();
                zs8.q((zs8) s.b, 109);
                u.c(s);
                p09 r = x09.r();
                r.c(false);
                r.d();
                u.d(r);
                by5Var.k((ar8) u.a());
            } else {
                by5Var.q(j09.n());
            }
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
        tm7 tm7Var = this.c;
        tm7Var.c = 0L;
        tm7Var.b = false;
        tm7Var.a();
        yv yvVar2 = this.d;
        synchronized (yvVar2.a) {
            if (yvVar2.b == 3) {
                return;
            }
            yvVar2.k(0);
            try {
                this.a.onBillingServiceDisconnected();
            } catch (Throwable th2) {
                kq7.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
