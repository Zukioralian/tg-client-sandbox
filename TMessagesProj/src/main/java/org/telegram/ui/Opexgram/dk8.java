package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class dk8 extends x2 {
    public static final Parcelable.Creator<dk8> CREATOR = new z68((byte) 18);
    public final int a;
    public final String b;

    public dk8(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
