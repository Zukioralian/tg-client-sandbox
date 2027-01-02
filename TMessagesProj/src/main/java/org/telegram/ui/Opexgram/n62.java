package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

public final class n62 extends x2 {
    public static final Parcelable.Creator<n62> CREATOR = new t99((byte) 3);
    public static final Scope[] w = new Scope[0];
    public static final nt1[] x = new nt1[0];
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account l;
    public nt1[] n;
    public nt1[] p;
    public final boolean r;
    public final int s;
    public boolean t;
    public final String v;

    public n62(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, nt1[] nt1VarArr, nt1[] nt1VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? w : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        nt1[] nt1VarArr3 = x;
        nt1[] nt1VarArr4 = nt1VarArr == null ? nt1VarArr3 : nt1VarArr;
        nt1VarArr3 = nt1VarArr2 != null ? nt1VarArr2 : nt1VarArr3;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = z3.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                gh2 ko9Var = queryLocalInterface instanceof gh2 ? (gh2) queryLocalInterface : new ko9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        ko9 ko9Var2 = (ko9) ko9Var;
                        Parcel n = ko9Var2.n(ko9Var2.p(), 2);
                        Account account3 = (Account) zp7.a(n, Account.CREATOR);
                        n.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.e = iBinder;
            account2 = account;
        }
        this.l = account2;
        this.f = scopeArr2;
        this.h = bundle2;
        this.n = nt1VarArr4;
        this.p = nt1VarArr3;
        this.r = z;
        this.s = i4;
        this.t = z2;
        this.v = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        t99.a(this, parcel, i);
    }
}
