package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;

public final class r99 extends f82 {
    public r99(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, android.content.Context context, android.os.Looper looper) {
        super(i, ny0Var, l82Var, m82Var, context, looper);
    }

    @Override // uu
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof j88 ? (j88) queryLocalInterface : new j88(iBinder);
    }

    @Override // uu
    public final nt1[] f() {
        return un7.c;
    }

    @Override // uu
    public final int i() {
        return 17895000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // uu
    public final boolean p() {
        return true;
    }

    @Override // uu
    public final boolean x() {
        return false;
    }
}
