package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class hj7 extends x2 {
    public static final Parcelable.Creator<hj7> CREATOR = new yi7((byte) 4);
    public String a;
    public Bundle b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.b(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
