package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class s99 extends x2 {
    public static final Parcelable.Creator<s99> CREATOR = new t99((byte) 6);
    public final byte[] a;

    public s99(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.c(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
