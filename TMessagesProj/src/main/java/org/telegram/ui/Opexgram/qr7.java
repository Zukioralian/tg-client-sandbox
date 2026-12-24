package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class qr7 extends x2 {
    public static final Parcelable.Creator<qr7> CREATOR = new vp7((byte) (10));
    public final int a;

    public qr7(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.s(parcel, r);
    }
}
