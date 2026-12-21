package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class lc7 extends x2 {
    public static final Parcelable.Creator<lc7> CREATOR = new na7((byte) 11);
    public final int a;
    public final ad7 b;

    public lc7(int i, ad7 ad7Var) {
        this.a = i;
        this.b = ad7Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 2, this.b, i);
        d09.s(parcel, r);
    }
}
