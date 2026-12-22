package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class lm8 extends x2 {
    public static final Parcelable.Creator<lm8> CREATOR = new z68((byte) 28);
    public final int a;
    public final int b;
    public final byte[] c;

    public lm8(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.c(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
