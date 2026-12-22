package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class j68 extends x2 {
    public static final Parcelable.Creator<j68> CREATOR = new py7((byte) 29);
    public final int a;
    public final ti8 b;

    public j68(int i, ti8 ti8Var) {
        this.a = i;
        this.b = ti8Var;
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
