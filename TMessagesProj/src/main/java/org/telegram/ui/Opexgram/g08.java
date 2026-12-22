package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class g08 extends x2 {
    public static final Parcelable.Creator<g08> CREATOR = new py7((byte) 4);
    public final int a;
    public final ArrayList b;

    public g08(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.p(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
