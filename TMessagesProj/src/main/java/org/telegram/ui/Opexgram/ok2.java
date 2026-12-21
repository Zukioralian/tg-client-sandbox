package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ok2 extends x2 {
    public static final Parcelable.Creator<ok2> CREATOR = new z68((byte) 2);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ok2);
    }

    public final int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        d09.s(parcel, d09.r(parcel, 20293));
    }
}
