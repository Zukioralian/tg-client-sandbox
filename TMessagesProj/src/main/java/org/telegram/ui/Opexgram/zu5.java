package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

public final class zu5 extends f82 {
    public final boolean F;
    public final ny0 G;
    public final Bundle H;
    public final Integer I;

    public zu5(Context context, Looper looper, ny0 ny0Var, Bundle bundle, l82 l82Var, m82 m82Var) {
        super(44, ny0Var, l82Var, m82Var, context, looper);
        this.F = true;
        this.G = ny0Var;
        this.H = bundle;
        this.I = (Integer) ny0Var.h;
    }

    public final void B(la7 la7Var) {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? x66.a(this.h).b() : null;
            Integer num = this.I;
            vy8.h(num);
            ad7 ad7Var = new ad7(2, account, num.intValue(), b);
            ec7 ec7Var = (ec7) k();
            lc7 lc7Var = new lc7(1, ad7Var);
            Parcel c = ec7Var.c();
            rb7.b(c, lc7Var);
            rb7.c(c, la7Var);
            ec7Var.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                la7Var.s(new rc7(1, new sz0(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof ec7 ? (ec7) queryLocalInterface : new ec7(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // uu
    public final Bundle h() {
        ny0 ny0Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ny0Var.d);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ny0Var.d);
        }
        return bundle;
    }

    @Override // uu
    public final int i() {
        return 12451000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // uu
    public final boolean w() {
        return this.F;
    }
}
