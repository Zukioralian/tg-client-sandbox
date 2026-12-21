package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class pd7 extends f82 {
    public final od7 F;

    public pd7(Context context, Looper looper, ny0 ny0Var, od7 od7Var, l82 l82Var, m82 m82Var) {
        super(68, ny0Var, l82Var, m82Var, context, looper);
        od7Var = od7Var == null ? od7.c : od7Var;
        by5 by5Var = new by5((byte) 12, false);
        by5Var.b = Boolean.FALSE;
        od7 od7Var2 = od7.c;
        od7Var.getClass();
        by5Var.b = Boolean.valueOf(od7Var.a);
        by5Var.c = od7Var.b;
        by5Var.c = jd7.a();
        this.F = new od7(by5Var);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof rd7 ? (rd7) queryLocalInterface : new rd7(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // uu
    public final Bundle h() {
        od7 od7Var = this.F;
        od7Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", od7Var.a);
        bundle.putString("log_session_id", od7Var.b);
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 12800000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
