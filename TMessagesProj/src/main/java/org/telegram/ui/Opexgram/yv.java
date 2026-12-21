package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.BillingController;

public class yv extends xv {
    public final Long A;
    public final bk7 B;
    public final String c;
    public final String d;
    public volatile jw f;
    public final Context g;
    public final by5 h;
    public volatile uh7 i;
    public volatile hm7 j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final dc9 x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public yv(dc9 dc9Var, Context context, BillingController billingController, wv wvVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = pk7.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        uu8 x = ev8.x();
        x.b();
        ev8.v((ev8) x.b);
        if (v != null) {
            x.b();
            ev8.w((ev8) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        ev8.t((ev8) x.b, packageName);
        x.b();
        ev8.q((ev8) x.b, nextLong);
        x.b();
        ev8.u((ev8) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        ev8.n((ev8) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            ev8.o((ev8) x.b, i2);
        } catch (Throwable th) {
            kq7.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new by5(this.g, (ev8) x.a());
        if (billingController == null) {
            kq7.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new jw(this.g, billingController, this.h);
        this.x = dc9Var;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new z42(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            kq7.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(yv yvVar, int i) {
        if (i != 0) {
            yvVar.k(0);
            return;
        }
        synchronized (yvVar.a) {
            if (yvVar.b == 3) {
                return;
            }
            yvVar.k(2);
            jw jwVar = yvVar.f != null ? yvVar.f : null;
            if (jwVar != null) {
                boolean z = yvVar.u;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                jwVar.a = z;
                dl9 dl9Var = (dl9) jwVar.f;
                Context context = (Context) jwVar.b;
                dl9Var.a(context, intentFilter2);
                boolean z2 = jwVar.a;
                dl9 dl9Var2 = (dl9) jwVar.e;
                if (z2) {
                    dl9Var2.b(context, intentFilter);
                } else {
                    dl9Var2.a(context, intentFilter);
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean q(yv yvVar) {
        boolean z;
        synchronized (yvVar.a) {
            z = yvVar.b == 1;
        }
        return z;
    }

    public static String v() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, kw kwVar, long j, boolean z) {
        try {
            int i2 = ms7.a;
            try {
                this.h.n(ms7.b(i, 2, kwVar, null, xt8.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                kq7.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            kq7.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void B(int i, kw kwVar, String str, long j, boolean z) {
        try {
            int i2 = ms7.a;
            try {
                this.h.n(ms7.b(i, 2, kwVar, str, xt8.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
            } catch (Throwable th) {
                kq7.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            kq7.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(kw kwVar) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new gv7(this, kwVar, (byte) 15));
    }

    @Override // xv
    public void a(k01 k01Var, l01 l01Var) {
        if (f(new ge7(this, l01Var, k01Var, (byte) 1), 30000L, new ad5(this, l01Var, k01Var, false, (byte) 2), r(), e()) == null) {
            kw u = u();
            x(25, 4, u);
            l01Var.c(u, k01Var.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x068a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02df  */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v40, types: [android.os.BaseBundle, android.os.Bundle] */
    @Override // xv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kw b(Activity activity, final jw jwVar) {
        String str;
        long j;
        String str2;
        kw kwVar;
        k15 k15Var;
        kw kwVar2;
        HashSet hashSet;
        kw a;
        long j2;
        boolean z;
        Future f;
        long j3;
        Object obj;
        int b;
        int i;
        boolean z2;
        int i2;
        long j4;
        String str3;
        boolean z3;
        String str4;
        boolean z4;
        long nextLong = new Random().nextLong();
        if (this.f == null || ((BillingController) this.f.c) == null) {
            kw kwVar3 = et7.o;
            y(12, kwVar3, nextLong);
            return kwVar3;
        }
        try {
            kq7.g("BillingClient", "Already connected or not opted into auto reconnection.");
            kw kwVar4 = et7.g;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = kwVar4.a;
            if (i3 == 0) {
                kq7.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                kq7.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            kq7.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!o()) {
            kw kwVar5 = et7.h;
            y(2, kwVar5, nextLong);
            C(kwVar5);
            return kwVar5;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) jwVar.f);
        qo7 qo7Var = (qo7) jwVar.e;
        Iterator it = arrayList.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            be4.c();
            return null;
        }
        eo7 eo7Var = (eo7) qo7Var.iterator();
        hw hwVar = (hw) (eo7Var.hasNext() ? eo7Var.next() : null);
        n15 n15Var = hwVar.a;
        String str5 = n15Var.c;
        String str6 = n15Var.d;
        if (str6.equals("subs") && !this.k) {
            kq7.h("BillingClient", "Current client doesn't support subscriptions.");
            kw kwVar6 = et7.j;
            A(9, kwVar6, nextLong, false);
            C(kwVar6);
            return kwVar6;
        }
        if (((String) jwVar.b) == null && ((String) jwVar.c) == null) {
            iw iwVar = (iw) jwVar.d;
            iwVar.getClass();
            if (iwVar.b == 0 && !jwVar.a) {
                qo7 qo7Var2 = (qo7) jwVar.e;
                if (qo7Var2 != null) {
                    int size = qo7Var2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                    }
                }
                if (arrayList.size() <= 1 && !this.q) {
                    kq7.h("BillingClient", "Current client doesn't support multi-item purchases.");
                    kw kwVar7 = et7.k;
                    A(19, kwVar7, nextLong, false);
                    C(kwVar7);
                    return kwVar7;
                }
                if (qo7Var.isEmpty() && !this.r) {
                    kq7.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                    kw kwVar8 = et7.m;
                    A(20, kwVar8, nextLong, false);
                    C(kwVar8);
                    return kwVar8;
                }
                if (((qo7) jwVar.e).isEmpty()) {
                    hw hwVar2 = (hw) ((qo7) jwVar.e).get(0);
                    int i5 = 1;
                    while (i5 < ((qo7) jwVar.e).size()) {
                        hw hwVar3 = (hw) ((qo7) jwVar.e).get(i5);
                        str = str5;
                        if (hwVar3.a.d.equals(hwVar2.a.d) || hwVar3.a.d.equals("play_pass_subs")) {
                            i5++;
                            str5 = str;
                        } else {
                            a = et7.a(5, "All products should have same ProductType.");
                        }
                    }
                    str = str5;
                    n15 n15Var2 = hwVar2.a;
                    String optString = n15Var2.b.optString("packageName");
                    HashMap hashMap = new HashMap();
                    HashSet hashSet2 = new HashSet();
                    j = nextLong;
                    qo7 qo7Var3 = (qo7) jwVar.e;
                    int size2 = qo7Var3.size();
                    str2 = str6;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            qo7 qo7Var4 = qo7Var3;
                            hw hwVar4 = (hw) qo7Var3.get(i6);
                            int i7 = size2;
                            n15 n15Var3 = hwVar4.a;
                            int i8 = i6;
                            ArrayList arrayList2 = n15Var3.h;
                            String str7 = n15Var3.c;
                            if (arrayList2 != null) {
                                hashSet = hashSet2;
                                if (hwVar4.b == null) {
                                    kwVar = et7.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str7);
                                    break;
                                }
                            } else {
                                hashSet = hashSet2;
                            }
                            if (hashMap.containsKey(str7)) {
                                kwVar = et7.a(5, "ProductId can not be duplicated. Invalid product id: " + n15Var3.c + ".");
                                break;
                            }
                            hashMap.put(n15Var3.c, hwVar4);
                            if (!n15Var2.d.equals("play_pass_subs") && !n15Var3.d.equals("play_pass_subs") && !optString.equals(n15Var3.b.optString("packageName"))) {
                                kwVar = et7.a(5, "All products must have the same package name.");
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            qo7Var3 = qo7Var4;
                            hashSet2 = hashSet;
                        } else {
                            Iterator it2 = hashSet2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str8 = (String) it2.next();
                                    if (hashMap.containsKey(str8)) {
                                        kwVar = et7.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str8 + ".");
                                        break;
                                    }
                                } else {
                                    ArrayList arrayList3 = n15Var2.i;
                                    String str9 = hwVar2.b;
                                    if (str9 != null && arrayList3 != null) {
                                        int size3 = arrayList3.size();
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= size3) {
                                                k15Var = null;
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i9);
                                            i9++;
                                            k15Var = (k15) obj2;
                                            if (str9.equals(k15Var.d)) {
                                                break;
                                            }
                                        }
                                        if (k15Var != null && k15Var.g != null) {
                                            kwVar = et7.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                        }
                                    }
                                    kwVar = et7.g;
                                }
                            }
                        }
                    }
                    kwVar2 = kwVar;
                    if (kwVar2 != et7.g) {
                        A(108, kwVar2, j, false);
                        C(kwVar2);
                        return kwVar2;
                    }
                    boolean z5 = false;
                    long j5 = j;
                    if (this.m) {
                        boolean z6 = this.n;
                        this.x.getClass();
                        this.x.getClass();
                        boolean z7 = this.y;
                        String str10 = this.c;
                        String str11 = this.d;
                        long longValue = this.A.longValue();
                        this.g.getPackageName();
                        int i10 = kq7.a;
                        z = false;
                        final Bundle bundle = new Bundle();
                        kq7.b(bundle, str10, str11, longValue);
                        bundle.putLong("billingClientTransactionId", j5);
                        byte b2 = ((iw) jwVar.d).b;
                        if (b2 != 0) {
                            bundle.putInt("prorationMode", b2);
                        }
                        if (!TextUtils.isEmpty((String) jwVar.b)) {
                            bundle.putString("accountId", (String) jwVar.b);
                        }
                        if (!TextUtils.isEmpty((String) jwVar.c)) {
                            bundle.putString("obfuscatedProfileId", (String) jwVar.c);
                        }
                        if (!TextUtils.isEmpty(((iw) jwVar.d).a)) {
                            bundle.putString("oldSkuPurchaseToken", ((iw) jwVar.d).a);
                        }
                        ((iw) jwVar.d).getClass();
                        if (z6) {
                            z3 = true;
                            bundle.putBoolean("enablePendingPurchases", true);
                        } else {
                            z3 = true;
                        }
                        if (z7) {
                            bundle.putBoolean("enableAlternativeBilling", z3);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        eo7 listIterator = ((qo7) jwVar.e).listIterator(0);
                        while (listIterator.hasNext()) {
                        }
                        if (!arrayList4.isEmpty()) {
                            kz7 n = qz7.n();
                            n.b();
                            qz7.o((qz7) n.b, arrayList4);
                            bundle.putByteArray("subscriptionProductReplacementParamsList", ((qz7) n.a()).a());
                        }
                        if (arrayList.isEmpty()) {
                            ArrayList arrayList5 = new ArrayList(qo7Var.size() - 1);
                            ArrayList arrayList6 = new ArrayList(qo7Var.size() - 1);
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = new ArrayList();
                            int i11 = 0;
                            while (i11 < qo7Var.size()) {
                                hw hwVar5 = (hw) qo7Var.get(i11);
                                n15 n15Var4 = hwVar5.a;
                                long j6 = j5;
                                if (!n15Var4.f.isEmpty()) {
                                    arrayList7.add(n15Var4.f);
                                }
                                arrayList8.add(hwVar5.b);
                                String str12 = n15Var4.g;
                                ArrayList arrayList11 = n15Var4.i;
                                if (arrayList11 != null && !arrayList11.isEmpty()) {
                                    ArrayList arrayList12 = n15Var4.i;
                                    int size4 = arrayList12.size();
                                    int i12 = 0;
                                    while (i12 < size4) {
                                        Object obj3 = arrayList12.get(i12);
                                        i12++;
                                        ArrayList arrayList13 = arrayList12;
                                        k15 k15Var2 = (k15) obj3;
                                        String str13 = str12;
                                        if (!TextUtils.isEmpty(k15Var2.f)) {
                                            str4 = k15Var2.f;
                                            break;
                                        }
                                        str12 = str13;
                                        arrayList12 = arrayList13;
                                    }
                                }
                                str4 = str12;
                                if (!TextUtils.isEmpty(str4)) {
                                    arrayList9.add(str4);
                                }
                                if (i11 > 0) {
                                    arrayList5.add(((hw) qo7Var.get(i11)).a.c);
                                    arrayList6.add(((hw) qo7Var.get(i11)).a.d);
                                }
                                i11++;
                                j5 = j6;
                            }
                            j2 = j5;
                            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList8);
                            if (!arrayList10.isEmpty()) {
                                bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList10);
                            }
                            if (!arrayList7.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList7);
                            }
                            if (!arrayList9.isEmpty()) {
                                bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList9);
                            }
                            if (!arrayList5.isEmpty()) {
                                bundle.putStringArrayList("additionalSkus", arrayList5);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList6);
                            }
                        } else {
                            ArrayList arrayList14 = new ArrayList();
                            Iterator it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                it3.next().getClass();
                                be4.c();
                                return null;
                            }
                            if (!arrayList14.isEmpty()) {
                                bundle.putStringArrayList("skuDetailsTokens", arrayList14);
                            }
                            if (arrayList.size() > 1) {
                                ArrayList arrayList15 = new ArrayList(arrayList.size() - 1);
                                ArrayList arrayList16 = new ArrayList(arrayList.size() - 1);
                                if (1 < arrayList.size()) {
                                    arrayList.get(1).getClass();
                                    be4.c();
                                    return null;
                                }
                                bundle.putStringArrayList("additionalSkus", arrayList15);
                                bundle.putStringArrayList("additionalSkuTypes", arrayList16);
                            }
                            j2 = j5;
                        }
                        if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                            kw kwVar9 = et7.l;
                            A(21, kwVar9, j2, false);
                            C(kwVar9);
                            return kwVar9;
                        }
                        if (TextUtils.isEmpty(hwVar.a.b.optString("packageName"))) {
                            z4 = false;
                        } else {
                            bundle.putString("skuPackageName", hwVar.a.b.optString("packageName"));
                            z4 = true;
                        }
                        Intent intent = activity.getIntent();
                        if (intent == null) {
                            kq7.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                            bundle.putString("proxyPackage", stringExtra);
                            try {
                                bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                            } catch (PackageManager.NameNotFoundException unused) {
                                bundle.putString("proxyPackageVersion", "package not found");
                            }
                        }
                        final int i13 = (!this.r || qo7Var.isEmpty()) ? (this.p && z4) ? 15 : this.n ? 9 : 6 : 17;
                        final String str14 = str;
                        final String r4 = str2;
                        f = f(new Callable(i13, str14, r4, jwVar, bundle) { // from class: br9
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ String c;
                            public final /* synthetic */ String d;
                            public final /* synthetic */ Bundle e;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.e = bundle;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Bundle c;
                                uh7 uh7Var;
                                yv yvVar = yv.this;
                                byte b3 = this.b;
                                String str15 = this.c;
                                String str16 = this.d;
                                Bundle bundle2 = this.e;
                                try {
                                    synchronized (yvVar.a) {
                                        uh7Var = yvVar.i;
                                    }
                                    if (uh7Var == null) {
                                        return kq7.c(107, et7.h);
                                    }
                                    return ((ih7) uh7Var).z(b3, yvVar.g.getPackageName(), str15, str16, bundle2);
                                } catch (DeadObjectException e2) {
                                    kw kwVar10 = et7.h;
                                    String a2 = ms7.a(e2);
                                    c = kq7.c(5, kwVar10);
                                    if (a2 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                                    }
                                    return c;
                                } catch (Exception e3) {
                                    kw kwVar11 = et7.f;
                                    String a3 = ms7.a(e3);
                                    c = kq7.c(5, kwVar11);
                                    if (a3 != null) {
                                        c.putString("ADDITIONAL_LOG_DETAILS", a3);
                                    }
                                    return c;
                                }
                            }
                        }, 5000L, null, this.e, e());
                        j3 = r4;
                        z5 = bundle;
                    } else {
                        j2 = j5;
                        z = false;
                        String r42 = str2;
                        f = f(new ge7(this, str, r42, (byte) 7), 5000L, null, this.e, e());
                        j3 = r42;
                    }
                    try {
                        if (f == null) {
                            try {
                                kw kwVar10 = et7.b;
                                A(25, kwVar10, j2, z);
                                C(kwVar10);
                                return kwVar10;
                            } catch (CancellationException e2) {
                                e = e2;
                                z5 = z;
                                j3 = j2;
                                kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                kw kwVar11 = et7.i;
                                B(4, kwVar11, ms7.a(e), j3, z5);
                                C(kwVar11);
                                return kwVar11;
                            } catch (TimeoutException e3) {
                                e = e3;
                                z5 = z;
                                j3 = j2;
                                kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                kw kwVar112 = et7.i;
                                B(4, kwVar112, ms7.a(e), j3, z5);
                                C(kwVar112);
                                return kwVar112;
                            } catch (Exception e4) {
                                e = e4;
                                z5 = z;
                                j3 = j2;
                                kq7.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                kw kwVar12 = et7.h;
                                B(5, kwVar12, ms7.a(e), j3, z5);
                                C(kwVar12);
                                return kwVar12;
                            }
                        }
                        z5 = z;
                        j3 = j2;
                        Bundle bundle2 = (Bundle) f.get(5000L, TimeUnit.MILLISECONDS);
                        int a2 = kq7.a("BillingClient", bundle2);
                        String f2 = kq7.f("BillingClient", bundle2);
                        if (a2 == 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j3);
                            intent2.putExtra("wasServiceAutoReconnected", z5);
                            activity.startActivity(intent2);
                            return et7.g;
                        }
                        kq7.h("BillingClient", "Unable to buy item, Error response code: " + a2);
                        kw a3 = et7.a(a2, f2);
                        try {
                            if (bundle2 != null) {
                                try {
                                    obj = bundle2.get("LOG_REASON");
                                } catch (Throwable th) {
                                    kq7.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                                }
                                if (obj != null) {
                                    if (obj instanceof Integer) {
                                        b = s47.b(((Integer) obj).intValue());
                                        i = 1;
                                        if (b == i) {
                                            b = 23;
                                        }
                                        if (bundle2 != null) {
                                            try {
                                                String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                                z2 = z5 ? 1 : 0;
                                                i2 = b;
                                                j4 = j3;
                                                str3 = string;
                                            } catch (Throwable th2) {
                                                kq7.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                                            }
                                            B(i2, a3, str3, j4, z2);
                                            C(a3);
                                            return a3;
                                        }
                                        z2 = z5 ? 1 : 0;
                                        i2 = b;
                                        j4 = j3;
                                        str3 = null;
                                        B(i2, a3, str3, j4, z2);
                                        C(a3);
                                        return a3;
                                    }
                                    kq7.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                }
                            }
                            B(i2, a3, str3, j4, z2);
                            C(a3);
                            return a3;
                        } catch (CancellationException e5) {
                            e = e5;
                            j3 = j4;
                            z5 = z2;
                            kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            kw kwVar1122 = et7.i;
                            B(4, kwVar1122, ms7.a(e), j3, z5);
                            C(kwVar1122);
                            return kwVar1122;
                        } catch (TimeoutException e6) {
                            e = e6;
                            j3 = j4;
                            z5 = z2;
                            kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            kw kwVar11222 = et7.i;
                            B(4, kwVar11222, ms7.a(e), j3, z5);
                            C(kwVar11222);
                            return kwVar11222;
                        } catch (Exception e7) {
                            e = e7;
                            j3 = j4;
                            z5 = z2;
                            kq7.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            kw kwVar122 = et7.h;
                            B(5, kwVar122, ms7.a(e), j3, z5);
                            C(kwVar122);
                            return kwVar122;
                        }
                        i = 1;
                        b = 1;
                        if (b == i) {
                        }
                        if (bundle2 != null) {
                        }
                        z2 = z5 ? 1 : 0;
                        i2 = b;
                        j4 = j3;
                        str3 = null;
                    } catch (CancellationException e8) {
                        e = e8;
                        kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        kw kwVar112222 = et7.i;
                        B(4, kwVar112222, ms7.a(e), j3, z5);
                        C(kwVar112222);
                        return kwVar112222;
                    } catch (TimeoutException e9) {
                        e = e9;
                        kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        kw kwVar1122222 = et7.i;
                        B(4, kwVar1122222, ms7.a(e), j3, z5);
                        C(kwVar1122222);
                        return kwVar1122222;
                    } catch (Exception e10) {
                        e = e10;
                        kq7.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        kw kwVar1222 = et7.h;
                        B(5, kwVar1222, ms7.a(e), j3, z5);
                        C(kwVar1222);
                        return kwVar1222;
                    }
                } else {
                    a = et7.g;
                    str = str5;
                }
                j = nextLong;
                kwVar2 = a;
                str2 = str6;
                if (kwVar2 != et7.g) {
                }
            }
        }
        if (!this.m) {
            kq7.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            kw kwVar13 = et7.e;
            A(18, kwVar13, nextLong, false);
            C(kwVar13);
            return kwVar13;
        }
        if (arrayList.size() <= 1) {
        }
        if (qo7Var.isEmpty()) {
        }
        if (((qo7) jwVar.e).isEmpty()) {
        }
        j = nextLong;
        kwVar2 = a;
        str2 = str6;
        if (kwVar2 != et7.g) {
        }
    }

    @Override // xv
    public void c(zd7 zd7Var, g0 g0Var) {
        if (f(new ge7(this, g0Var, zd7Var, (byte) 2), 30000L, new gv7(this, g0Var, (byte) 16), r(), e()) == null) {
            kw u = u();
            x(25, 7, u);
            eo7 eo7Var = qo7.b;
            br7 br7Var = br7.e;
            g0Var.j(u, new r65(br7Var, br7Var));
        }
    }

    @Override // xv
    public void d(BillingController billingController) {
        l(billingController);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(kq7.a, new w34(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(l01 l01Var, String str, kw kwVar, int i, String str2, Exception exc) {
        kq7.i("BillingClient", str2, exc);
        z(i, 4, kwVar, ms7.a(exc));
        l01Var.c(kwVar, str);
    }

    public final void h(ar8 ar8Var) {
        try {
            by5 by5Var = this.h;
            int i = this.l;
            by5Var.getClass();
            try {
                uu8 uu8Var = (uu8) ((ev8) by5Var.b).g();
                uu8Var.b();
                ev8.p((ev8) uu8Var.b, i);
                by5Var.b = (ev8) uu8Var.a();
                by5Var.k(ar8Var);
            } catch (Throwable th) {
                kq7.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            kq7.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void i(zr8 zr8Var) {
        try {
            by5 by5Var = this.h;
            int i = this.l;
            by5Var.getClass();
            try {
                uu8 uu8Var = (uu8) ((ev8) by5Var.b).g();
                uu8Var.b();
                ev8.p((ev8) uu8Var.b, i);
                ev8 ev8Var = (ev8) uu8Var.a();
                by5Var.b = ev8Var;
                try {
                    by5Var.s(zr8Var, ev8Var);
                } catch (Throwable th) {
                    kq7.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                kq7.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            kq7.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void j(int i, kw kwVar) {
        try {
            int i2 = ms7.a;
            oq8 oq8Var = (oq8) ms7.b(i, 6, kwVar, null, xt8.BROADCAST_ACTION_UNSPECIFIED).g();
            p09 r = x09.r();
            r.c(false);
            r.d();
            oq8Var.d(r);
            h((ar8) oq8Var.a());
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i) {
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            kq7.g("BillingClient", "Setting clientState from " + (b != 0 ? b != 1 ? b != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
            this.b = i;
        }
    }

    public final void l(zv zvVar) {
        int i;
        kw kwVar;
        kw kwVar2;
        synchronized (this.a) {
            if (o()) {
                kwVar = t();
            } else {
                if (this.b == 1) {
                    kq7.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    kwVar2 = et7.c;
                    j(37, kwVar2);
                } else if (this.b == 3) {
                    kq7.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    kwVar2 = et7.h;
                    j(38, kwVar2);
                } else {
                    k(1);
                    m();
                    kq7.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new hm7(this, zvVar);
                    tm7 tm7Var = this.j.b;
                    tm7Var.c = 0L;
                    tm7Var.b = false;
                    tm7Var.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                kq7.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        kwVar = t();
                                    } else if (this.b != 1) {
                                        kq7.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        kwVar2 = et7.h;
                                        j(105, kwVar2);
                                    } else {
                                        hm7 hm7Var = this.j;
                                        if (this.g.bindService(intent2, hm7Var, 1)) {
                                            kq7.g("BillingClient", "Service was bonded successfully.");
                                            kwVar = null;
                                        } else {
                                            kq7.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            kq7.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    k(0);
                    kq7.g("BillingClient", "Billing service unavailable on device.");
                    kw kwVar3 = et7.a;
                    j(i, kwVar3);
                    kwVar = kwVar3;
                }
                kwVar = kwVar2;
            }
        }
        if (kwVar != null) {
            zvVar.onBillingSetupFinished(kwVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                } catch (Throwable th) {
                    try {
                        kq7.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } finally {
                        this.i = null;
                        this.j = null;
                    }
                }
            }
        }
    }

    public final boolean n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bk7 bk7Var = this.B;
        if (bk7Var == null) {
            f67.j("ticker");
            return false;
        }
        long a = bk7Var.a();
        long j = 30000;
        int i = 1;
        long j2 = 30000;
        while (i <= 3) {
            try {
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                kq7.i("BillingClient", "Error during reconnection attempt: ", e);
            }
            if (Math.max(0L, j2) <= 0) {
                kq7.h("BillingClient", "No time remaining for reconnection attempt.");
                return o();
            }
            kq7.g("BillingClient", "Already connected or not opted into auto reconnection.");
            kw kwVar = et7.g;
            timeUnit.getClass();
            int i2 = kwVar.a;
            if (i2 == 0) {
                kq7.g("BillingClient", "Reconnection succeeded with result: " + i2);
                return o();
            }
            kq7.h("BillingClient", "Reconnection failed with result: " + i2);
            j2 = j - (((bk7Var.a() - a) + 0) / 1000000);
            long j3 = j;
            long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
            if (j2 < pow) {
                kq7.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                return o();
            }
            if (i < 3 && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j3 - (((bk7Var.a() - a) + 0) / 1000000);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    kq7.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                }
            }
            i++;
            j = j3;
        }
        kq7.h("BillingClient", "Max retries reached.");
        return o();
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final Handler r() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final jq9 s(kw kwVar, int i, String str, Exception exc) {
        kq7.i("BillingClient", str, exc);
        z(i, 7, kwVar, ms7.a(exc));
        return new jq9(kwVar.c, new ArrayList(), new ArrayList(), kwVar.a);
    }

    public final kw t() {
        kq7.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ir8 s = zr8.s();
        s.b();
        zr8.r((zr8) s.b, 6);
        p09 r = x09.r();
        r.b();
        x09.q((x09) r.b);
        r.c(false);
        r.d();
        s.b();
        zr8.q((zr8) s.b, (x09) r.a());
        i((zr8) s.a());
        return et7.g;
    }

    public final kw u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return et7.h;
                }
            }
            return et7.f;
        }
    }

    public final by5 w(kw kwVar, int i, String str, Exception exc) {
        z(i, 9, kwVar, ms7.a(exc));
        kq7.i("BillingClient", str, exc);
        return new by5(kwVar, null, false, (byte) 20);
    }

    public final void x(int i, int i2, kw kwVar) {
        try {
            int i3 = ms7.a;
            h(ms7.b(i, i2, kwVar, null, xt8.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void y(int i, kw kwVar, long j) {
        try {
            int i2 = ms7.a;
            try {
                this.h.l(ms7.b(i, 2, kwVar, null, xt8.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
            } catch (Throwable th) {
                kq7.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            kq7.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(int i, int i2, kw kwVar, String str) {
        try {
            int i3 = ms7.a;
            h(ms7.b(i, i2, kwVar, str, xt8.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            kq7.i("BillingClient", "Unable to log.", th);
        }
    }

    public yv(dc9 dc9Var, Context context, wv wvVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = pk7.a;
        this.c = "8.0.0";
        String v = v();
        this.d = v;
        this.g = context.getApplicationContext();
        uu8 x = ev8.x();
        x.b();
        ev8.v((ev8) x.b);
        if (v != null) {
            x.b();
            ev8.w((ev8) x.b, v);
        }
        String packageName = this.g.getPackageName();
        x.b();
        ev8.t((ev8) x.b, packageName);
        x.b();
        ev8.q((ev8) x.b, nextLong);
        x.b();
        ev8.u((ev8) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        ev8.n((ev8) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            ev8.o((ev8) x.b, i2);
        } catch (Throwable th) {
            kq7.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new by5(this.g, (ev8) x.a());
        kq7.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new jw(this.g, null, this.h);
        this.x = dc9Var;
        this.g.getPackageName();
    }
}
