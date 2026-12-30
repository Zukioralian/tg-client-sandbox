package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.Objects;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.BillingController;

public final class zr7 extends yv {
    public final Context C;
    public volatile byte D;
    public volatile oj7 E;
    public volatile s87 F;
    public volatile ScheduledExecutorService G;

    public zr7(dc9 dc9Var, Context context, wv wvVar) {
        super(dc9Var, context, wvVar);
        this.D = (byte) 0;
        this.C = context;
    }

    public final ow7 D(int i) {
        if (!I()) {
            kq7.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, et7.a(-1, "Billing Override Service connection is disconnected."));
            return new dw7(0);
        }
        ap7 ap7Var = new ap7(this, i);
        dh9 dh9Var = new dh9();
        dh9Var.c = new gq9();
        ho9 ho9Var = new ho9(dh9Var);
        dh9Var.b = ho9Var;
        dh9Var.a = ap7.class;
        try {
            ap7Var.a(dh9Var);
            dh9Var.a = "billingOverrideService.getBillingOverride";
            return ho9Var;
        } catch (Exception e) {
            tf8 tf8Var = new tf8(e);
            t69 t69Var = ue9.f;
            qm9 qm9Var = ho9Var.b;
            if (t69Var.d(qm9Var, null, tf8Var)) {
                ue9.d(qm9Var);
            }
            return ho9Var;
        }
    }

    public final void E(int i, int i2, kw kwVar) {
        int i3 = ms7.a;
        ar8 b = ms7.b(i, i2, kwVar, null, xt8.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.k(b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(int i, n01 n01Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        ow7 D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            ky7 ky7Var = new ky7();
            ky7Var.l = D;
            cn2 cn2Var = new cn2();
            cn2Var.b = ky7Var;
            ky7Var.n = scheduledExecutorService.schedule(cn2Var, 28500L, timeUnit);
            D.b(cn2Var, ou7.a);
            D = ky7Var;
        }
        kx kxVar = new kx();
        kxVar.c = (byte) i;
        kxVar.a = n01Var;
        kxVar.b = runnable;
        kxVar.d = this;
        D.b(new gv7(D, kxVar, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // yv, xv
    public final void a(final k01 k01Var, final l01 l01Var) {
        F(4, new n01() { // from class: ro7
            @Override // n01
            public final void accept(Object obj) {
                String str = k01Var.a;
                l01Var.c((kw) obj, str);
            }
        }, new ad5(this, k01Var, l01Var, false, (byte) 6));
    }

    final void H(zd7 callback, g0 result) {
        super.c(callback, result);
    }

    final void G(k01 callback, l01 result) {
        super.a(callback, result);
    }

    @Override // yv, xv
    public final kw b(Activity activity, jw jwVar) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(102, 28, et7.p);
            kq7.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, et7.p);
            kq7.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            kw a = et7.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, jwVar);
        } catch (Exception e3) {
            kw kwVar = et7.f;
            E(103, 2, kwVar);
            kq7.i("BillingClientTesting", "An internal error occurred.", e3);
            return kwVar;
        }
    }

    @Override // yv, xv
    public final void c(zd7 zd7Var, g0 g0Var) {
        F(7, new j02(g0Var, (byte) 2), new ad5(this, zd7Var, g0Var, false, (byte) 5));
    }

    @Override // yv, xv
    public final void d(BillingController billingController) {
        synchronized (this) {
            if (I()) {
                kq7.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = ms7.a;
                zr8 c = ms7.c(26, xt8.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                by5 by5Var = this.h;
                by5Var.getClass();
                try {
                    by5Var.s(c, (ev8) by5Var.b);
                } catch (Throwable th) {
                    kq7.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                byte b = 1;
                if (this.D == 1) {
                    kq7.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    kq7.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, et7.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    kq7.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new s87(this, b);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.C;
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        b = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                kq7.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    kq7.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    kq7.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            b = 39;
                        }
                    }
                    this.D = (byte) 0;
                    kq7.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(b, 26, et7.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        super.d(billingController);
    }

    public zr7(dc9 dc9Var, Context context, BillingController billingController, wv wvVar) {
        super(dc9Var, context, billingController, wvVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
