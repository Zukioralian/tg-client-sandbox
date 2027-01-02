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
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.BillingResult;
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
    public boolean y;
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

    @Override // xv
    public kw b(Activity activity, final jw jwVar) {
        long transactionId = new Random().nextLong();
        if (this.f == null || ((BillingController) this.f.c) == null) {
            kw result = et7.o;
            y(12, result, transactionId);
            return result;
        }
        try {
            kq7.g("BillingClient", "Already connected or not opted into auto reconnection.");
            kw result = et7.g;
            TimeUnit.MILLISECONDS.getClass();
            int responseCode = result.a;
            if (responseCode == 0) {
                kq7.g("BillingClient", "Reconnection succeeded with result: " + responseCode);
            } else {
                kq7.h("BillingClient", "Reconnection failed with result: " + responseCode);
            }
        } catch (Exception exception) {
            if (exception instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            kq7.i("BillingClient", "Error during reconnection attempt: ", exception);
        }
        if (!o()) {
            kw result = et7.h;
            y(2, result, transactionId);
            C(result);
            return result;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList legacyProducts = new ArrayList();
        legacyProducts.addAll((ArrayList) jwVar.f);
        qo7 products = (qo7) jwVar.e;
        Iterator legacyIterator = legacyProducts.iterator();
        if ((legacyIterator.hasNext() ? legacyIterator.next() : null) != null) {
            be4.c();
            return null;
        }
        eo7 productIterator = (eo7) products.iterator();
        hw firstProduct = (hw) (productIterator.hasNext() ? productIterator.next() : null);
        String productId = firstProduct.a.c;
        String productType = firstProduct.a.d;
        if (productType.equals("subs") && !this.k) {
            kq7.h("BillingClient", "Current client doesn't support subscriptions.");
            kw result = et7.j;
            A(9, result, transactionId, false);
            C(result);
            return result;
        }
        boolean requiresExtraParams = ((String) jwVar.b) != null || ((String) jwVar.c) != null;
        if (!requiresExtraParams) {
            iw replacement = (iw) jwVar.d;
            replacement.getClass();
            requiresExtraParams = replacement.b != 0 || jwVar.a;
            if (!requiresExtraParams) {
                qo7 productParams = (qo7) jwVar.e;
                if (productParams != null) {
                    int size = productParams.size();
                    for (int index = 0; index < size; index++) {
                        hw product = (hw) productParams.get(index);
                    }
                }
            }
        }
        if (requiresExtraParams && !this.m) {
            kq7.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            kw result = et7.e;
            A(18, result, transactionId, false);
            C(result);
            return result;
        }
        if (legacyProducts.size() > 1 && !this.q) {
            kq7.h("BillingClient", "Current client doesn't support multi-item purchases.");
            kw result = et7.k;
            A(19, result, transactionId, false);
            C(result);
            return result;
        }
        if (!products.isEmpty() && !this.r) {
            kq7.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            kw result = et7.m;
            A(20, result, transactionId, false);
            C(result);
            return result;
        }
        kw validationResult;
        validateProducts: {
            if (((qo7) jwVar.e).isEmpty()) {
                validationResult = et7.g;
                break validateProducts;
            }
            hw firstParams = (hw) ((qo7) jwVar.e).get(0);
            for (int index = 1; index < ((qo7) jwVar.e).size(); index++) {
                hw params = (hw) ((qo7) jwVar.e).get(index);
                if (!params.a.d.equals(firstParams.a.d) && !params.a.d.equals("play_pass_subs")) {
                    validationResult = et7.a(5, "All products should have same ProductType.");
                    break validateProducts;
                }
            }
            n15 firstDetails = firstParams.a;
            String packageName = firstDetails.b.optString("packageName");
            HashMap productsById = new HashMap();
            HashSet oldProductIds = new HashSet();
            qo7 productParams = (qo7) jwVar.e;
            int size = productParams.size();
            for (int index = 0; index < size; index++) {
                hw params = (hw) productParams.get(index);
                n15 details = params.a;
                String id = details.c;
                if (details.h != null && params.b == null) {
                    validationResult = et7.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + id);
                    break validateProducts;
                }
                if (productsById.containsKey(id)) {
                    validationResult = et7.a(5, "ProductId can not be duplicated. Invalid product id: " + details.c + ".");
                    break validateProducts;
                }
                productsById.put(details.c, params);
                if (!firstDetails.d.equals("play_pass_subs") && !details.d.equals("play_pass_subs") && !packageName.equals(details.b.optString("packageName"))) {
                    validationResult = et7.a(5, "All products must have the same package name.");
                    break validateProducts;
                }
            }
            Iterator oldProductIterator = oldProductIds.iterator();
            while (oldProductIterator.hasNext()) {
                String oldProductId = (String) oldProductIterator.next();
                if (productsById.containsKey(oldProductId)) {
                    hw oldProduct = (hw) productsById.get(oldProductId);
                    validationResult = et7.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + oldProductId + ".");
                    break validateProducts;
                }
            }
            ArrayList offers = firstDetails.i;
            String offerToken = firstParams.b;
            if (offerToken != null && offers != null) {
                k15 selectedOffer = null;
                int offerCount = offers.size();
                for (int index = 0; index < offerCount; index++) {
                    k15 offer = (k15) offers.get(index);
                    if (offerToken.equals(offer.d)) {
                        selectedOffer = offer;
                        break;
                    }
                }
                if (selectedOffer != null && selectedOffer.g != null) {
                    validationResult = et7.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                    break validateProducts;
                }
            }
            validationResult = et7.g;
        }
        if (validationResult != et7.g) {
            A(108, validationResult, transactionId, false);
            C(validationResult);
            return validationResult;
        }
        boolean wasServiceAutoReconnected = false;
        Future future;
        if (this.m) {
            boolean enablePendingPurchases = this.n;
            this.x.getClass();
            this.x.getClass();
            boolean enableAlternativeBilling = this.y;
            String libraryVersion = this.c;
            String sdkVersion = this.d;
            long clientId = this.A.longValue();
            this.g.getPackageName();
            int unused = kq7.a;
            Bundle request = new Bundle();
            kq7.b(request, libraryVersion, sdkVersion, clientId);
            request.putLong("billingClientTransactionId", transactionId);
            byte prorationMode = ((iw) jwVar.d).b;
            if (prorationMode != 0) {
                request.putInt("prorationMode", prorationMode);
            }
            if (!TextUtils.isEmpty((String) jwVar.b)) {
                request.putString("accountId", (String) jwVar.b);
            }
            if (!TextUtils.isEmpty((String) jwVar.c)) {
                request.putString("obfuscatedProfileId", (String) jwVar.c);
            }
            if (!TextUtils.isEmpty(((iw) jwVar.d).a)) {
                request.putString("oldSkuPurchaseToken", ((iw) jwVar.d).a);
            }
            ((iw) jwVar.d).getClass();
            if (enablePendingPurchases) {
                request.putBoolean("enablePendingPurchases", true);
            }
            if (enableAlternativeBilling) {
                request.putBoolean("enableAlternativeBilling", true);
            }
            ArrayList replacementParams = new ArrayList();
            eo7 replacementIterator = ((qo7) jwVar.e).listIterator(0);
            while (replacementIterator.hasNext()) {
                hw product = (hw) replacementIterator.next();
            }
            if (!replacementParams.isEmpty()) {
                kz7 replacementBuilder = qz7.n();
                replacementBuilder.b();
                qz7.o((qz7) replacementBuilder.b, replacementParams);
                request.putByteArray("subscriptionProductReplacementParamsList", ((qz7) replacementBuilder.a()).a());
            }
            if (legacyProducts.isEmpty()) {
                ArrayList additionalSkus = new ArrayList(products.size() - 1);
                ArrayList additionalTypes = new ArrayList(products.size() - 1);
                ArrayList detailsTokens = new ArrayList();
                ArrayList offerTokens = new ArrayList();
                ArrayList documentIds = new ArrayList();
                ArrayList autoPayThresholds = new ArrayList();
                for (int index = 0; index < products.size(); index++) {
                    hw product = (hw) products.get(index);
                    n15 details = product.a;
                    if (!details.f.isEmpty()) {
                        detailsTokens.add(details.f);
                    }
                    offerTokens.add(product.b);
                    String documentId = details.g;
                    if (details.i != null && !details.i.isEmpty()) {
                        ArrayList offers = details.i;
                        int offerCount = offers.size();
                        for (int offerIndex = 0; offerIndex < offerCount; offerIndex++) {
                            k15 offer = (k15) offers.get(offerIndex);
                            if (!TextUtils.isEmpty(offer.f)) {
                                documentId = offer.f;
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(documentId)) {
                        documentIds.add(documentId);
                    }
                    if (index > 0) {
                        additionalSkus.add(((hw) products.get(index)).a.c);
                        additionalTypes.add(((hw) products.get(index)).a.d);
                    }
                }
                request.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", offerTokens);
                if (!autoPayThresholds.isEmpty()) {
                    request.putIntegerArrayList("autoPayBalanceThresholdList", autoPayThresholds);
                }
                if (!detailsTokens.isEmpty()) {
                    request.putStringArrayList("skuDetailsTokens", detailsTokens);
                }
                if (!documentIds.isEmpty()) {
                    request.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", documentIds);
                }
                if (!additionalSkus.isEmpty()) {
                    request.putStringArrayList("additionalSkus", additionalSkus);
                    request.putStringArrayList("additionalSkuTypes", additionalTypes);
                }
            } else {
                ArrayList detailsTokens = new ArrayList();
                Iterator iterator = legacyProducts.iterator();
                if (iterator.hasNext()) {
                    iterator.next().getClass();
                    be4.c();
                    return null;
                }
                if (!detailsTokens.isEmpty()) {
                    request.putStringArrayList("skuDetailsTokens", detailsTokens);
                }
                if (legacyProducts.size() > 1) {
                    ArrayList additionalSkus = new ArrayList(legacyProducts.size() - 1);
                    ArrayList additionalTypes = new ArrayList(legacyProducts.size() - 1);
                    if (1 < legacyProducts.size()) {
                        legacyProducts.get(1).getClass();
                        be4.c();
                        return null;
                    }
                    request.putStringArrayList("additionalSkus", additionalSkus);
                    request.putStringArrayList("additionalSkuTypes", additionalTypes);
                }
            }
            if (request.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                kw result = et7.l;
                A(21, result, transactionId, wasServiceAutoReconnected);
                C(result);
                return result;
            }
            boolean hasPackageName = !TextUtils.isEmpty(firstProduct.a.b.optString("packageName"));
            if (hasPackageName) {
                request.putString("skuPackageName", firstProduct.a.b.optString("packageName"));
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                kq7.h("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String proxyPackage = intent.getStringExtra("PROXY_PACKAGE");
                request.putString("proxyPackage", proxyPackage);
                try {
                    request.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(proxyPackage, 0).versionName);
                } catch (PackageManager.NameNotFoundException exception) {
                    request.putString("proxyPackageVersion", "package not found");
                }
            }
            int apiVersion = this.r && !products.isEmpty() ? 17 : this.p && hasPackageName ? 15 : this.n ? 9 : 6;
            future = f(new br9(this, apiVersion, productId, productType, jwVar, request), 5000L, null, this.e, e());
        } else {
            future = f(new ge7(this, productId, productType, (byte) 7), 5000L, null, this.e, e());
        }
        try {
            if (future == null) {
                kw result = et7.b;
                A(25, result, transactionId, wasServiceAutoReconnected);
                C(result);
                return result;
            }
            Bundle response = (Bundle) future.get(5000L, TimeUnit.MILLISECONDS);
            int responseCode = kq7.a("BillingClient", response);
            String debugMessage = kq7.f("BillingClient", response);
            if (responseCode == 0) {
                Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent.putExtra("BUY_INTENT", (PendingIntent) response.getParcelable("BUY_INTENT"));
                intent.putExtra("billingClientTransactionId", transactionId);
                intent.putExtra("wasServiceAutoReconnected", wasServiceAutoReconnected);
                activity.startActivity(intent);
                return et7.g;
            }
            kq7.h("BillingClient", "Unable to buy item, Error response code: " + responseCode);
            kw result = et7.a(responseCode, debugMessage);
            int logReason = 1;
            if (response != null) {
                try {
                    Object reason = response.get("LOG_REASON");
                    if (reason instanceof Integer) {
                        logReason = s47.b(((Integer) reason).intValue());
                    } else if (reason != null) {
                        kq7.h("BillingClient", "Unexpected type for bundle log reason: " + reason.getClass().getName());
                    }
                } catch (Throwable exception) {
                    kq7.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(exception.getMessage())));
                }
            }
            if (logReason == 1) {
                logReason = 23;
            }
            String logDetails = null;
            if (response != null) {
                try {
                    logDetails = response.getString("ADDITIONAL_LOG_DETAILS");
                } catch (Throwable exception) {
                    kq7.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(exception.getMessage())));
                }
            }
            B(logReason, result, logDetails, transactionId, wasServiceAutoReconnected);
            C(result);
            return result;
        } catch (TimeoutException | CancellationException exception) {
            kq7.i("BillingClient", "Time out while launching billing flow. Try to reconnect", exception);
            kw result = et7.i;
            B(4, result, ms7.a(exception), transactionId, wasServiceAutoReconnected);
            C(result);
            return result;
        } catch (Exception exception) {
            kq7.i("BillingClient", "Exception while launching billing flow. Try to reconnect", exception);
            kw result = et7.h;
            B(5, result, ms7.a(exception), transactionId, wasServiceAutoReconnected);
            C(result);
            return result;
        }
    }

    @Override // xv
    public void c(zd7 zd7Var, g0 g0Var) {
        if (f(new ge7(this, g0Var, zd7Var, (byte) 2), 30000L, new gv7(this, g0Var, (byte) 16), r(), e()) == null) {
            kw u = u();
            x(25, 7, u);
            eo7 eo7Var = qo7.b;
            br7 br7Var = br7.e;
            BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) g0Var.b, u, java.util.Collections.emptyList());
        }
    }

    @Override // xv
    public void d(final BillingController billingController) {
        l(new zv() {
            @Override
            public void onBillingServiceDisconnected() {
                billingController.onBillingServiceDisconnected();
            }

            @Override
            public void onBillingSetupFinished(kw result) {
                billingController.onBillingSetupFinished(BillingResult.newBuilder()
                        .setResponseCode(result.a)
                        .setDebugMessage(result.c)
                        .setOnPurchasesUpdatedSubResponseCode(result.b)
                        .build());
            }
        });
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
            this.b = (byte) i;
        }
    }

    public final void l(zv zvVar) {
        int i;
        kw kwVar;
        kw kwVar2 = null;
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
