package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ag6 extends x2 {
    public static final Parcelable.Creator<ag6> CREATOR = new vn8((byte) 25);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        long j = this.a;
        d09.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        d09.q(parcel, 3, 8);
        parcel.writeLong(j2);
        d09.s(parcel, r);
    }
}
