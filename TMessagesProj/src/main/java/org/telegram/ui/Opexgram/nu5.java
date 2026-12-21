package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class nu5 extends x2 {
    public static final Parcelable.Creator<nu5> CREATOR = new ke7((byte) 22);
    public ArrayList a;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.n(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
