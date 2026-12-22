package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class ab7 extends f82 {
    public ab7(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof nc7 ? (nc7) queryLocalInterface : new nc7(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override // uu
    public final nt1[] f() {
        return cn7.c;
    }

    @Override // uu
    public final int i() {
        return 253600000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // uu
    public final boolean p() {
        return true;
    }
}
