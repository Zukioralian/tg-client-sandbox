package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class lr8 extends x2 {
    public static final Parcelable.Creator<lr8> CREATOR = new vn8((byte) 8);
    public final byte[] a;

    public lr8(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.c(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
