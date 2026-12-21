package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

public final class id7 extends f82 {
    public final Bundle F;

    public id7(ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(212, ny0Var, l82Var, m82Var, context, looper);
        this.F = new Bundle();
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof ce7 ? (ce7) queryLocalInterface : new ce7(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // uu
    public final nt1[] f() {
        return fn7.b;
    }

    @Override // uu
    public final Bundle h() {
        return this.F;
    }

    @Override // uu
    public final int i() {
        return 17895000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // uu
    public final boolean p() {
        return true;
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
