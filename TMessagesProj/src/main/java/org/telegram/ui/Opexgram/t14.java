package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class t14 extends x2 {
    public static final Parcelable.Creator<t14> CREATOR = new up9((byte) 11);
    public final String a;
    public final int b;
    public final String c;

    public t14(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.l(parcel, 4, this.c);
        d09.s(parcel, r);
    }
}
