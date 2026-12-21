package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class zc7 extends f82 {
    public final yd6 F;

    public zc7(Context context, Looper looper, ny0 ny0Var, yd6 yd6Var, l82 l82Var, m82 m82Var) {
        super(270, ny0Var, l82Var, m82Var, context, looper);
        this.F = yd6Var;
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof pc7 ? (pc7) queryLocalInterface : new pc7(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // uu
    public final nt1[] f() {
        return cn7.c;
    }

    @Override // uu
    public final Bundle h() {
        yd6 yd6Var = this.F;
        yd6Var.getClass();
        Bundle bundle = new Bundle();
        String str = yd6Var.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 203400000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // uu
    public final boolean p() {
        return true;
    }
}
