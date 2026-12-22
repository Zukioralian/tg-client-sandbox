package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class af9 extends f82 {
    public af9(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof ch7 ? (ch7) queryLocalInterface : new ch7(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // uu
    public final nt1[] f() {
        return qn7.e;
    }

    @Override // uu
    public final int i() {
        return 12451000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
