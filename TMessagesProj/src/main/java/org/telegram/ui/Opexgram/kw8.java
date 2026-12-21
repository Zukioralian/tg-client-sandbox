package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class kw8 extends x2 {
    public static final Parcelable.Creator<kw8> CREATOR = new vn8((byte) 16);
    public final int a;
    public final float b;
    public final int c;

    public kw8(float f, int i, int i2, int i3) {
        if (i != 1) {
            bq2.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(1);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
