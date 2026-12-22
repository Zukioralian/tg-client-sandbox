package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

public final class lh9 extends f82 {
    public lh9(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }
    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return queryLocalInterface instanceof mm9 ? (mm9) queryLocalInterface : new mm9(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // uu
    public final nt1[] f() {
        return new nt1[]{hn7.b, hn7.a};
    }

    @Override // uu
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 13000000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
