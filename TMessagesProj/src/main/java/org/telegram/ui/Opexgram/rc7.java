package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class rc7 extends x2 {
    public static final Parcelable.Creator<rc7> CREATOR = new na7((byte) 12);
    public final int a;
    public final sz0 b;
    public final cd7 c;

    public rc7(int i, sz0 sz0Var, cd7 cd7Var) {
        this.a = i;
        this.b = sz0Var;
        this.c = cd7Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 2, this.b, i);
        d09.k(parcel, 3, this.c, i);
        d09.s(parcel, r);
    }
}
