package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class h58 extends x2 {
    public static final Parcelable.Creator<h58> CREATOR = new py7((byte) 26);
    public final int a;
    public final ez7 b;

    public h58(int i, ez7 ez7Var) {
        this.a = i;
        this.b = ez7Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 3, this.b, i);
        d09.s(parcel, r);
    }
}
