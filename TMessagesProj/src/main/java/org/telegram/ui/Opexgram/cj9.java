package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class cj9 extends x2 {
    public static final Parcelable.Creator<cj9> CREATOR = new t99((byte) 20);
    public final int a;
    public final ArrayList b;
    public final tv8 c;

    public cj9(int i, ArrayList arrayList, tv8 tv8Var) {
        this.a = i;
        this.b = arrayList;
        this.c = tv8Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.p(parcel, 2, this.b);
        d09.k(parcel, 3, this.c, i);
        d09.s(parcel, r);
    }
}
