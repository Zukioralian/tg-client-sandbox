package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class ar9 extends f82 {
    public ar9(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof fm8 ? (fm8) queryLocalInterface : new fm8(iBinder);
    }

    @Override // uu
    public final nt1[] f() {
        return in7.b;
    }

    @Override // uu
    public final int i() {
        return 12451000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
