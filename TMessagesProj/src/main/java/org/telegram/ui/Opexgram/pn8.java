package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class pn8 extends x2 {
    public static final Parcelable.Creator<pn8> CREATOR = new vn8((byte) 0);
    public final int a;
    public final long b;
    public final ArrayList c;

    public pn8(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        d09.p(parcel, 4, this.c);
        d09.s(parcel, r);
    }
}
