package org.telegram.ui.Opexgram;
import android.os.Parcel;

public final /* synthetic */ class ap7 {
    public final byte a;
    public final Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ap7(int i, Object obj) {
        this.a = (byte) i;
        this.b = obj;
    }

    public final String a(dh9 dh9Var) {
        zr7 zr7Var = (zr7) this.b;
        byte b = this.a;
        try {
            if (zr7Var.E == null) {
                throw null;
            }
            oj7 oj7Var = zr7Var.E;
            String packageName = zr7Var.C.getPackageName();
            String str = b != 2 ? b != 3 ? b != 4 ? b != 5 ? b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            jr7 jr7Var = new jr7(dh9Var);
            si7 si7Var = (si7) oj7Var;
            Parcel v = si7Var.v();
            v.writeString(packageName);
            v.writeString(str);
            int i = qi7.a;
            v.writeStrongBinder(jr7Var);
            try {
                si7Var.b.transact(1, v, null, 1);
                v.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                v.recycle();
                throw th;
            }
        } catch (Exception e) {
            zr7Var.E(95, 28, et7.p);
            kq7.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            dh9Var.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ap7(zr7 zr7Var, int i) {
        this.b = zr7Var;
        this.a = (byte) i;
    }
}
