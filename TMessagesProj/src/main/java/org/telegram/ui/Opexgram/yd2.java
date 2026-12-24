package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class yd2 extends x2 {
    public static final Parcelable.Creator<yd2> CREATOR = new vp7((byte) (3));
    public final String a;
    public final byte[] b;
    public final int c;

    public yd2(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.c(parcel, 3, this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
