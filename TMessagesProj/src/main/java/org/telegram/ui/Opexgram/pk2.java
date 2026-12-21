package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class pk2 extends x2 {
    public static final Parcelable.Creator<pk2> CREATOR = new z68((byte) 9);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof pk2);
    }

    public final int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        d09.s(parcel, d09.r(parcel, 20293));
    }
}
