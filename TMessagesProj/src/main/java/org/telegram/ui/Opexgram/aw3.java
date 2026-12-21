package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class aw3 extends x2 {
    public static final Parcelable.Creator<aw3> CREATOR = new ji3((byte) 29);
    public final boolean a;
    public final int b;

    public aw3(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.s(parcel, r);
    }
}
