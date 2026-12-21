package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.ArrayList;

public final class f03 extends x2 {
    public static final Parcelable.Creator<f03> CREATOR = new up9((byte) 17);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public f03(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.p(parcel, 1, Collections.unmodifiableList(this.a));
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.s(parcel, r);
    }
}
