package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class pf8 extends x2 {
    public static final Parcelable.Creator<pf8> CREATOR = new z68((byte) 21);
    public final y19[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public pf8(y19[] y19VarArr, String str, boolean z, Account account) {
        this.a = y19VarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pf8) {
            pf8 pf8Var = (pf8) obj;
            if (rx8.a(this.b, pf8Var.b) && rx8.a(Boolean.valueOf(this.c), Boolean.valueOf(pf8Var.c)) && rx8.a(this.d, pf8Var.d) && Arrays.equals(this.a, pf8Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.o(parcel, 1, this.a, i);
        d09.l(parcel, 2, this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.k(parcel, 4, this.d, i);
        d09.s(parcel, r);
    }
}
