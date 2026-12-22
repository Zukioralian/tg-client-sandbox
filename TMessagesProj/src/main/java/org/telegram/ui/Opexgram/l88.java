package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class l88 extends x2 {
    public static final Parcelable.Creator<l88> CREATOR = new py7((byte) 19);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        d09.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeFloat(f);
        d09.s(parcel, r);
    }
}
