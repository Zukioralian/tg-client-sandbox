package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

public final class oi5 extends x2 {
    public static final Parcelable.Creator<oi5> CREATOR = new vn8((byte) 10);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.k(parcel, 3, this.b, i);
        d09.k(parcel, 4, this.c, i);
        long j = this.d;
        d09.q(parcel, 5, 8);
        parcel.writeLong(j);
        d09.c(parcel, 6, this.e);
        d09.s(parcel, r);
        this.c = null;
    }
}
