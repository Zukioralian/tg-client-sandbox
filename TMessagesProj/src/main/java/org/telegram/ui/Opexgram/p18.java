package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

public final class p18 extends x2 {
    public static final Parcelable.Creator<p18> CREATOR = new py7((byte) 10);
    public final int a;
    public final ParcelFileDescriptor b;

    public p18(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 3, this.b, i);
        d09.s(parcel, r);
    }
}
