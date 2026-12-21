package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

public final class ad7 extends x2 {
    public static final Parcelable.Creator<ad7> CREATOR = new na7((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public ad7(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 2, this.b, i);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.k(parcel, 4, this.d, i);
        d09.s(parcel, r);
    }
}
