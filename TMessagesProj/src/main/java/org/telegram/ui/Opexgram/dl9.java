package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import org.telegram.messenger.BillingController;

public final class dl9 extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ jw c;

    public dl9(jw jwVar, boolean z) {
        this.c = jwVar;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        try {
        Throwable th = null;
        dl9 dl9Var;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    dl9Var = this;
                    context.registerReceiver(dl9Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    dl9Var = this;
                    context.registerReceiver(dl9Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                dl9Var.a = true;
            } catch (Throwable th$1) {
                th = th$1;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void c(Bundle bundle, kw kwVar, int i, xt8 xt8Var, long j, boolean z) {
        h78 b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            jw jwVar = this.c;
            if (byteArray == null) {
                ((by5) jwVar.d).m(ms7.b(23, i, kwVar, null, xt8Var), j, z);
                return;
            }
            by5 by5Var = (by5) jwVar.d;
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            int i2 = h78.a;
            synchronized (h78.class) {
                try {
                    int i3 = h78.a;
                    ck8 ck8Var = ck8.c;
                    b = j98.b();
                    int i4 = h78.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            by5Var.m(ar8.n(byteArray2, b), j, z);
        } catch (Throwable unused) {
            kq7.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        xt8 xt8Var;
        kw e;
        long j;
        ArrayList arrayList;
        kw kwVar = null;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        xt8 xt8Var2 = xt8.LOCAL_PURCHASES_UPDATED_ACTION;
        xt8 xt8Var3 = xt8.PURCHASES_UPDATED_ACTION;
        xt8 xt8Var4 = xt8.ALTERNATIVE_BILLING_ACTION;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                xt8Var = xt8Var3;
            }
            xt8Var = xt8.BROADCAST_ACTION_UNSPECIFIED;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                xt8Var = xt8Var4;
            }
            xt8Var = xt8.BROADCAST_ACTION_UNSPECIFIED;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                xt8Var = xt8Var2;
            }
            xt8Var = xt8.BROADCAST_ACTION_UNSPECIFIED;
        }
        int i = (xt8Var.equals(xt8Var2) || xt8Var.equals(xt8Var4)) ? 2 : xt8Var.equals(xt8Var3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        jw jwVar = this.c;
        if (extras == null) {
            kq7.h("BillingBroadcastManager", "Bundle is null.");
            by5 by5Var = (by5) jwVar.d;
            kw kwVar2 = et7.f;
            by5Var.k(ms7.b(11, i, kwVar2, null, xt8Var));
            BillingController billingController = (BillingController) jwVar.c;
            if (billingController != null) {
                billingController.onPurchasesUpdated(toBillingResult(kwVar2), null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = kq7.a;
            n0 a = kw.a();
            a.a = kq7.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                kq7.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    kq7.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    a.b = intValue;
                    a.c = kq7.f("BillingBroadcastManager", intent.getExtras());
                    e = a.a();
                } else {
                    kq7.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                }
            }
            intValue = 0;
            a.b = intValue;
            a.c = kq7.f("BillingBroadcastManager", intent.getExtras());
            e = a.a();
        } else {
            e = kq7.e("BillingBroadcastManager", intent);
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!xt8Var.equals(xt8Var3) && !xt8Var.equals(xt8Var2)) {
            if (xt8Var.equals(xt8Var4)) {
                if (e.a != 0) {
                    c(extras, e, i, xt8Var, j2, z);
                    BillingController billingController2 = (BillingController) jwVar.c;
                    eo7 eo7Var = qo7.b;
                    billingController2.onPurchasesUpdated(toBillingResult(e), br7.e);
                    return;
                }
                jwVar.getClass();
                kq7.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                by5 by5Var2 = (by5) jwVar.d;
                kw kwVar3 = et7.f;
                by5Var2.m(ms7.b(77, i, kwVar3, null, xt8Var), j2, z);
                BillingController billingController3 = (BillingController) jwVar.c;
                eo7 eo7Var2 = qo7.b;
                billingController3.onPurchasesUpdated(toBillingResult(kwVar3), br7.e);
                return;
            }
            return;
        }
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            Purchase j3 = kq7.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
            if (j3 == null) {
                kq7.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (e.a != 0) {
                    by5 by5Var3 = (by5) jwVar.d;
                    zr8 c = ms7.c(i, xt8Var);
                    by5Var3.getClass();
                    try {
                        ir8 ir8Var = (ir8) c.g();
                        zw8 zw8Var = (zw8) c.n().g();
                        zw8Var.b();
                        zx8.n((zx8) zw8Var.b, z);
                        ir8Var.b();
                        zr8.p((zr8) ir8Var.b, (zx8) zw8Var.a());
                        zr8 zr8Var = (zr8) ir8Var.a();
                        ev8 ev8Var = (ev8) by5Var3.b;
                        if (j2 != j) {
                            uu8 uu8Var = (uu8) ev8Var.g();
                            uu8Var.b();
                            ev8.r((ev8) uu8Var.b, j2);
                            ev8Var = (ev8) uu8Var.a();
                        }
                        by5Var3.s(zr8Var, ev8Var);
                    } catch (Throwable th) {
                        kq7.i("BillingLogger", "Unable to log.", th);
                    }
                    kwVar = e;
                } else {
                    kwVar = e;
                    c(extras, kwVar, i, xt8Var, j2, z);
                }
                ((BillingController) jwVar.c).onPurchasesUpdated(toBillingResult(kwVar), arrayList);
            }
            arrayList2.add(j3);
        } else {
            j = 0;
            kq7.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                Purchase j4 = kq7.j(stringArrayList.get(i3), stringArrayList2.get(i3));
                if (j4 != null) {
                    arrayList2.add(j4);
                }
            }
        }
        arrayList = arrayList2;
        if (e.a != 0) {
        }
        ((BillingController) jwVar.c).onPurchasesUpdated(toBillingResult(kwVar), arrayList);
    }

    private static BillingResult toBillingResult(kw kwVar) {
        return BillingResult.newBuilder().setResponseCode(kwVar.a).setDebugMessage(kwVar.c).build();
    }
}
