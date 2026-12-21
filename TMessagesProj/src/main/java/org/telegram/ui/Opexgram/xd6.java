package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class xd6 extends x2 {
    public static final Parcelable.Creator<xd6> CREATOR = new na7((byte) 0);
    public final int a;
    public List b;

    public xd6(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.p(parcel, 2, this.b);
        d09.s(parcel, r);
    }
}
