package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class ot4 extends x2 {
    public static final Parcelable.Creator<ot4> CREATOR = new ke7((byte) 15);
    public int a;
    public Bundle b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        d09.b(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
