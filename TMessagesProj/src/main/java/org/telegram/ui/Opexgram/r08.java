package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class r08 extends x2 {
    public static final Parcelable.Creator<r08> CREATOR = new py7((byte) 5);
    public final int a;
    public final fi7 b;

    public r08(int i, fi7 fi7Var) {
        this.a = i;
        this.b = fi7Var;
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
