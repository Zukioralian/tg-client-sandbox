package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class bg7 extends f82 {
    public final Context F;

    public bg7(ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(45, ny0Var, l82Var, m82Var, context, looper);
        this.F = context;
    }

    @Override // uu
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof am8 ? (am8) queryLocalInterface : new am8(iBinder);
    }

    @Override // uu
    public final int i() {
        return 12200000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
