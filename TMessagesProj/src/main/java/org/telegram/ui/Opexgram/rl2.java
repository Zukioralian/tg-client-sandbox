package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class rl2 extends x2 {
    public static final Parcelable.Creator<rl2> CREATOR = new t99((byte) 10);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.s(parcel, r);
    }
}
