package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class qw7 extends f82 {
    public qw7(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof v28 ? (v28) queryLocalInterface : new v28(iBinder);
    }

    @Override // uu
    public final nt1[] f() {
        return co7.b;
    }

    @Override // uu
    public final int i() {
        return 261200000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
