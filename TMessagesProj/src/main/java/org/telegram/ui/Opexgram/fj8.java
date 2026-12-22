package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class fj8 extends x2 {
    public static final Parcelable.Creator<fj8> CREATOR = new z68((byte) 16);
    public final int a;
    public final ao7 b;

    public fj8(int i, ao7 ao7Var) {
        this.a = i;
        this.b = ao7Var;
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
