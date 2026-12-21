package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

public final class bj9 extends x2 {
    public static final Parcelable.Creator<bj9> CREATOR = new t99((byte) 19);
    public String[] a;
    public int[] b;
    public RemoteViews c;
    public byte[] d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.m(parcel, 1, this.a);
        d09.g(parcel, 2, this.b);
        d09.k(parcel, 3, this.c, i);
        d09.c(parcel, 4, this.d);
        d09.s(parcel, r);
    }
}
