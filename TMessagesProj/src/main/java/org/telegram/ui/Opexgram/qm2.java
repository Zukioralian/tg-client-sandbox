package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class qm2 extends x2 {
    public static final Parcelable.Creator<qm2> CREATOR = new t99((byte) 18);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.h(parcel, 2, this.a);
        d09.l(parcel, 4, this.b);
        d09.l(parcel, 5, this.c);
        d09.h(parcel, 6, this.d);
        boolean z = this.e;
        d09.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.l(parcel, 8, this.f);
        d09.s(parcel, r);
    }
}
