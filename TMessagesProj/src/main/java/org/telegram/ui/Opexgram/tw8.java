package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class tw8 extends f82 {
    public tw8(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
        return queryLocalInterface instanceof ff9 ? (ff9) queryLocalInterface : new ff9(iBinder);
    }

    @Override // uu
    public final int i() {
        return 11925000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.clearcut.internal.IClearcutLoggerService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.clearcut.service.START";
    }
}
