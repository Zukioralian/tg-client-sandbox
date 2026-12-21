package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class uz0 extends x2 {
    public static final Parcelable.Creator<uz0> CREATOR = new vn8((byte) 26);
    public final wg5 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public uz0(wg5 wg5Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = wg5Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.g(parcel, 4, this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        d09.g(parcel, 6, this.f);
        d09.s(parcel, r);
    }
}
