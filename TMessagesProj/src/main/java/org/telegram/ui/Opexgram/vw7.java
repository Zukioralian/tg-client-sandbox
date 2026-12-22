package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class vw7 extends x2 {
    public static final Parcelable.Creator<vw7> CREATOR = new py7((byte) 17);
    public final long a;
    public final yd2[] b;
    public final int c;
    public final boolean d;

    public vw7(long j, yd2[] yd2VarArr, int i, boolean z) {
        this.a = j;
        this.b = yd2VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        d09.o(parcel, 3, this.b, i);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.s(parcel, r);
    }
}
