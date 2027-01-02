package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import java.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.BillingController;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class ge7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ge7(yv yvVar, x55 x55Var, String str) {
        this.a = (byte) 3;
        this.b = x55Var;
        this.c = str;
        Objects.requireNonNull(yvVar);
        this.d = yvVar;
    }

    private final Object a() {
        uh7 uh7Var;
        int readInt;
        String str;
        yv yvVar = (yv) this.b;
        l01 l01Var = (l01) this.c;
        k01 k01Var = (k01) this.d;
        if (!yvVar.n()) {
            kw kwVar = et7.h;
            yvVar.x(2, 4, kwVar);
            l01Var.c(kwVar, k01Var.a);
            return null;
        }
        String str2 = k01Var.a;
        try { if (false) OpexgramThrow.declare(DeadObjectException.class);
            kq7.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (yvVar.a) {
                uh7Var = yvVar.i;
            }
            if (uh7Var == null) {
                yvVar.g(l01Var, str2, et7.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = yvVar.n;
            Context context = yvVar.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = yvVar.n;
                String str3 = yvVar.c;
                String str4 = yvVar.d;
                long longValue = yvVar.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    kq7.b(bundle, str3, str4, longValue);
                }
                Bundle x = ((ih7) uh7Var).x(packageName, str2, bundle);
                readInt = x.getInt("RESPONSE_CODE");
                str = kq7.f("BillingClient", x);
            } else {
                String packageName2 = context.getPackageName();
                ih7 ih7Var = (ih7) uh7Var;
                Parcel v = ih7Var.v();
                v.writeInt(3);
                v.writeString(packageName2);
                v.writeString(str2);
                Parcel w = ih7Var.w(v, 5);
                readInt = w.readInt();
                w.recycle();
                str = "";
            }
            kw a = et7.a(readInt, str);
            if (readInt == 0) {
                kq7.g("BillingClient", "Successfully consumed purchase.");
                l01Var.c(a, str2);
                return null;
            }
            yvVar.g(l01Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            yvVar.g(l01Var, str2, et7.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            yvVar.g(l01Var, str2, et7.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ad, code lost:

        r0 = r1.s(et7.h, 107, "Service has been reset to null.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object b() throws JSONException {
        Exception e = null;
        jq9 jq9Var = null;
        int i;
        uh7 uh7Var;
        int i2;
        int i3;
        yv yvVar = (yv) this.b;
        g0 g0Var = (g0) this.c;
        zd7 zd7Var = (zd7) this.d;
        Exception exc = null;
        if (!yvVar.n()) {
            kw kwVar = et7.h;
            yvVar.x(2, 7, kwVar);
            eo7 eo7Var = qo7.b;
            br7 br7Var = br7.e;
            BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) g0Var.b, kwVar, java.util.Collections.emptyList());
            return null;
        }
        if (!yvVar.r) {
            kq7.h("BillingClient", "Querying product details is not supported.");
            kw kwVar2 = et7.m;
            yvVar.x(20, 7, kwVar2);
            eo7 eo7Var2 = qo7.b;
            br7 br7Var2 = br7.e;
            BillingController.deliverLegacyProductDetails((BillingController.ProductDetailsResponseListenerLegacy) g0Var.b, kwVar2, java.util.Collections.emptyList());
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        String str = ((q65) ((qo7) zd7Var.a).get(0)).b;
        qo7 qo7Var = (qo7) zd7Var.a;
        int size = qo7Var.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                jq9Var = new jq9("", arrayList, arrayList2, 0);
                break;
            }
            int i6 = i5 + 20;
            ArrayList arrayList3 = new ArrayList(qo7Var.subList(i5, i6 > size ? size : i6));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i7 = i4; i7 < size2; i7++) {
                arrayList4.add(((q65) arrayList3.get(i7)).a);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str2 = yvVar.c;
            bundle.putString("playBillingLibraryVersion", str2);
            try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                synchronized (yvVar.a) {
                    uh7Var = yvVar.i;
                }
                if (uh7Var == null) {
                    break;
                }
                if (yvVar.s) {
                    yvVar.x.getClass();
                }
                yvVar.g.getPackageName();
                yvVar.g.getPackageName();
                yvVar.g.getPackageName();
                yvVar.g.getPackageName();
                i = 43;
                try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                    Bundle C = ((ih7) uh7Var).C(true != yvVar.t ? 17 : 20, yvVar.g.getPackageName(), str, bundle, kq7.d(str2, yvVar.d, arrayList3, new do9(), yvVar.A.longValue()));
                    if (C == null) {
                        jq9Var = yvVar.s(et7.n, 44, "queryProductDetailsAsync got empty product details response.", null);
                        break;
                    }
                    if (C.containsKey("DETAILS_LIST")) {
                        ArrayList<String> stringArrayList = C.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            jq9Var = yvVar.s(et7.n, 46, "queryProductDetailsAsync got null response list", null);
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = stringArrayList.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            try { if (false) OpexgramThrow.declare(JSONException.class);
                                n15 n15Var = new n15(stringArrayList.get(i8));
                                kq7.g("BillingClient", "Got product details: ".concat(n15Var.toString()));
                                arrayList5.add(n15Var);
                                i8++;
                                qo7Var = qo7Var;
                            } catch (JSONException e$1) {
                                jq9Var = yvVar.s(et7.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e);
                            }
                        }
                        qo7 qo7Var2 = qo7Var;
                        ArrayList<String> stringArrayList2 = C.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            if (stringArrayList2 != null) {
                                int size4 = stringArrayList2.size();
                                int i9 = 0;
                                while (i9 < size4) {
                                    String str3 = stringArrayList2.get(i9);
                                    i9++;
                                    ir6 ir6Var = new ir6(str3);
                                    kq7.g("BillingClient", "Got unfetchedProduct: ".concat(ir6Var.toString()));
                                    arrayList6.add(ir6Var);
                                }
                            } else {
                                int size5 = arrayList3.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj = arrayList3.get(i10);
                                    i10++;
                                    q65 q65Var = (q65) obj;
                                    int size6 = arrayList5.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size6) {
                                            i2 = size5;
                                            i3 = size;
                                            arrayList6.add(new ir6(new JSONObject().put("productId", q65Var.a).put(TeXSymbolParser.TYPE_ATTR, q65Var.b).put("statusCode", 0).toString()));
                                            break;
                                        }
                                        Object obj2 = arrayList5.get(i11);
                                        i11++;
                                        n15 n15Var2 = (n15) obj2;
                                        i2 = size5;
                                        i3 = size;
                                        if (!q65Var.a.equals(n15Var2.c) || !q65Var.b.equals(n15Var2.d)) {
                                            size5 = i2;
                                            size = i3;
                                        }
                                    }
                                    size5 = i2;
                                    size = i3;
                                }
                            }
                            arrayList.addAll(arrayList5);
                            arrayList2.addAll(arrayList6);
                            i5 = i6;
                            qo7Var = qo7Var2;
                            size = size;
                            exc = null;
                            i4 = 0;
                        } catch (JSONException e2) {
                            jq9Var = yvVar.s(et7.a(6, "Error trying to decode SkuDetails."), 47, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e2);
                        }
                    } else {
                        int a = kq7.a("BillingClient", C);
                        String f = kq7.f("BillingClient", C);
                        jq9Var = a != 0 ? yvVar.s(et7.a(a, f), 23, rq5.o(a, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : yvVar.s(et7.a(6, f), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                } catch (DeadObjectException e3) {
                    e = e3;
                    jq9Var = yvVar.s(et7.h, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    g0Var.j(et7.a(jq9Var.a, (String) jq9Var.d), new r65((ArrayList) jq9Var.b, (ArrayList) jq9Var.c));
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    jq9Var = yvVar.s(et7.f, i, "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    g0Var.j(et7.a(jq9Var.a, (String) jq9Var.d), new r65((ArrayList) jq9Var.b, (ArrayList) jq9Var.c));
                    return null;
                }
            } catch (DeadObjectException e5) {
                e = e5;
                i = 43;
            } catch (Exception e6) {
                e = e6;
            }
        }
        g0Var.j(et7.a(jq9Var.a, (String) jq9Var.d), new r65((ArrayList) jq9Var.b, (ArrayList) jq9Var.c));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x008c, code lost:

        r0 = r2.w(et7.h, 107, "Service has been reset to null", r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c() {
        Exception e = null;
        Throwable th = null;
        Exception exc;
        by5 w = null;
        ArrayList arrayList;
        uh7 uh7Var;
        kw a;
        int i;
        yv yvVar = (yv) this.d;
        Exception exc2 = null;
        int i2 = 9;
        if (!yvVar.n()) {
            kw kwVar = et7.h;
            yvVar.x(2, 9, kwVar);
            x55 x55Var = (x55) this.b;
            eo7 eo7Var = qo7.b;
            x55Var.a(kwVar, br7.e);
            return null;
        }
        String str = (String) this.c;
        if (TextUtils.isEmpty(str)) {
            kq7.h("BillingClient", "Please provide a valid product type.");
            kw kwVar2 = et7.d;
            yvVar.x(50, 9, kwVar2);
            x55 x55Var2 = (x55) this.b;
            eo7 eo7Var2 = qo7.b;
            x55Var2.a(kwVar2, br7.e);
            return null;
        }
        kq7.g("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList2 = new ArrayList();
        boolean z = yvVar.n;
        yvVar.x.getClass();
        yvVar.x.getClass();
        long longValue = yvVar.A.longValue();
        Bundle bundle = new Bundle();
        kq7.b(bundle, yvVar.c, yvVar.d, longValue);
        int i3 = 1;
        if (z) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String str2 = null;
        while (true) {
            try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                synchronized (yvVar.a) {
                    try {
                        uh7Var = yvVar.i;
                    } catch (Throwable th$1) {
                        th = th$1;
                        exc = exc2;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (DeadObjectException e$1) {
                                    e = e$1;
                                    w = yvVar.w(et7.h, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    x55 x55Var3 = (x55) this.b;
                                    kw kwVar3 = (kw) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                } catch (Exception e2) {
                                    e = e2;
                                    w = yvVar.w(et7.f, 52, "Got exception trying to get purchases try to reconnect", e);
                                    arrayList = (ArrayList) w.b;
                                    x55 x55Var32 = (x55) this.b;
                                    kw kwVar32 = (kw) w.c;
                                    if (arrayList != null) {
                                    }
                                    return exc;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                if (uh7Var == null) {
                    break;
                }
                Bundle B = yvVar.n ? ((ih7) uh7Var).B(yvVar.w ? 26 : yvVar.v ? 24 : yvVar.s ? 19 : i2, yvVar.g.getPackageName(), str, str2, bundle) : ((ih7) uh7Var).A(yvVar.g.getPackageName(), str, str2);
                kw kwVar4 = et7.f;
                if (B == null) {
                    kq7.h("BillingClient", "getPurchase() got null owned items list");
                    i = 54;
                } else {
                    int a2 = kq7.a("BillingClient", B);
                    String f = kq7.f("BillingClient", B);
                    n0 a3 = kw.a();
                    a3.a = a2;
                    a3.c = f;
                    a = a3.a();
                    if (a2 != 0) {
                        kq7.h("BillingClient", "getPurchase() failed. Response code: " + a2);
                        i = 23;
                    } else if (B.containsKey("INAPP_PURCHASE_ITEM_LIST") && B.containsKey("INAPP_PURCHASE_DATA_LIST") && B.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                        ArrayList<String> stringArrayList = B.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = B.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList3 = B.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        if (stringArrayList == null) {
                            kq7.h("BillingClient", "Bundle returned from getPurchase() contains null SKUs list.");
                            i = 56;
                        } else if (stringArrayList2 == null) {
                            kq7.h("BillingClient", "Bundle returned from getPurchase() contains null purchases list.");
                            i = 57;
                        } else if (stringArrayList3 == null) {
                            kq7.h("BillingClient", "Bundle returned from getPurchase() contains null signatures list.");
                            i = 58;
                        } else {
                            a = et7.g;
                            i = i3;
                        }
                    } else {
                        kq7.h("BillingClient", "Bundle returned from getPurchase() doesn't contain required fields.");
                        i = 55;
                    }
                    if (a == et7.g) {
                        w = yvVar.w(a, i, "Purchase bundle invalid", exc2);
                        break;
                    }
                    ArrayList<String> stringArrayList4 = B.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList5 = B.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    ArrayList<String> stringArrayList6 = B.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                    exc = exc2;
                    boolean z2 = false;
                    for (int i4 = 0; i4 < stringArrayList5.size(); i4++) {
                        String str3 = stringArrayList5.get(i4);
                        String str4 = stringArrayList6.get(i4);
                        kq7.g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList4.get(i4))));
                        try {
                            Purchase purchase = new Purchase(str3, str4);
                            if (TextUtils.isEmpty(purchase.getPurchaseToken())) {
                                kq7.h("BillingClient", "BUG: empty/null token!");
                                z2 = true;
                            }
                            arrayList2.add(purchase);
                        } catch (JSONException e3) {
                            w = yvVar.w(et7.f, 51, "Got an exception trying to decode the purchase!", e3);
                        }
                    }
                    if (z2) {
                        i2 = 9;
                        yvVar.x(26, 9, kwVar4);
                    } else {
                        i2 = 9;
                    }
                    str2 = B.getString("INAPP_CONTINUATION_TOKEN");
                    kq7.g("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                    if (TextUtils.isEmpty(str2)) {
                        w = new by5(et7.g, arrayList2, false, (byte) 20);
                        break;
                    }
                    exc2 = exc;
                    i3 = 1;
                }
                a = kwVar4;
                if (a == et7.g) {
                }
            } catch (DeadObjectException e4) {
                e = e4;
                exc = exc2;
            } catch (Exception e5) {
                e = e5;
                exc = exc2;
            }
        }
        exc = exc2;
        arrayList = (ArrayList) w.b;
        x55 x55Var322 = (x55) this.b;
        kw kwVar322 = (kw) w.c;
        if (arrayList != null) {
            x55Var322.a(kwVar322, arrayList);
        } else {
            eo7 eo7Var3 = qo7.b;
            x55Var322.a(kwVar322, br7.e);
        }
        return exc;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        Bundle c;
        uh7 uh7Var;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((SharedPreferences) this.b).getBoolean((String) this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return Integer.valueOf(((SharedPreferences) this.b).getInt((String) this.c, ((Integer) this.d).intValue()));
            case 5:
                return Long.valueOf(((SharedPreferences) this.b).getLong((String) this.c, ((Long) this.d).longValue()));
            case 6:
                return ((SharedPreferences) this.b).getString((String) this.c, (String) this.d);
            default:
                yv yvVar = (yv) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try { if (false) OpexgramThrow.declare(DeadObjectException.class);
                    synchronized (yvVar.a) {
                        uh7Var = yvVar.i;
                    }
                    if (uh7Var == null) {
                        return kq7.c(107, et7.h);
                    }
                    return ((ih7) uh7Var).y(yvVar.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    kw kwVar = et7.h;
                    String a = ms7.a(e);
                    c = kq7.c(5, kwVar);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    kw kwVar2 = et7.f;
                    String a2 = ms7.a(e2);
                    c = kq7.c(5, kwVar2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public /* synthetic */ ge7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
