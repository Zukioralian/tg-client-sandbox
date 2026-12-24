package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;

public final class lf7 extends f82 {
    public final Context F;
    public final byte G;
    public final String H;
    public final boolean I;
    public final boolean J;

    /* JADX WARN: Multi-variable type inference failed */
    public lf7(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(4, ny0Var, l82Var, m82Var, context, looper);
        this.F = context;
        this.G = (byte) (i);
        this.H = null;
        this.I = true;
        this.J = true;
    }

    public final Bundle B() {
        String packageName = this.F.getPackageName();
        Bundle bundle = new Bundle();
        bundle.putInt("com.google.android.gms.wallet.EXTRA_ENVIRONMENT", this.G);
        bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_ANDROID_PAY_BRAND", this.J);
        bundle.putString("androidPackageName", packageName);
        String str = this.H;
        if (!TextUtils.isEmpty(str)) {
            bundle.putParcelable("com.google.android.gms.wallet.EXTRA_BUYER_ACCOUNT", new Account(str, "com.google"));
        }
        bundle.putInt("com.google.android.gms.wallet.EXTRA_THEME", this.I ? 1 : 0);
        return bundle;
    }

    @Override // uu
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IOwService");
        return queryLocalInterface instanceof sm9 ? (sm9) queryLocalInterface : new sm9(iBinder);
    }

    @Override // uu
    public final nt1[] f() {
        return io7.b;
    }

    @Override // uu
    public final int i() {
        return 12600000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.wallet.internal.IOwService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.wallet.service.BIND";
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
