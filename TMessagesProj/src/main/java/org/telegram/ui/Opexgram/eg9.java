package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class eg9 extends x2 {
    public static final Parcelable.Creator<eg9> CREATOR = new t99((byte) (13));
    public final float a;
    public final int b;

    public eg9(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.s(parcel, r);
    }
}
