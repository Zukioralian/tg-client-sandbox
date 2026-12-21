package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

public final class s87 implements ServiceConnection {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        oj7 si7Var;
        switch (this.a) {
            case 0:
                t87 t87Var = (t87) this.b;
                t87Var.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                t87Var.a().post(new q87(this, iBinder));
                break;
            default:
                kq7.g("BillingClientTesting", "Billing Override Service connected.");
                zr7 zr7Var = (zr7) this.b;
                int i = aj7.b;
                if (iBinder == null) {
                    si7Var = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    si7Var = queryLocalInterface instanceof oj7 ? (oj7) queryLocalInterface : new si7(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                zr7Var.E = si7Var;
                zr7Var.D = (byte) 2;
                int i2 = ms7.a;
                zr8 c = ms7.c(26, xt8.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                by5 by5Var = zr7Var.h;
                by5Var.getClass();
                try {
                    by5Var.s(c, (ev8) by5Var.b);
                    break;
                } catch (Throwable th) {
                    kq7.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                t87 t87Var = (t87) this.b;
                t87Var.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                t87Var.a().post(new r87(this, b));
                break;
            default:
                kq7.h("BillingClientTesting", "Billing Override Service disconnected.");
                zr7 zr7Var = (zr7) this.b;
                zr7Var.E = null;
                zr7Var.D = (byte) 0;
                break;
        }
    }
}
