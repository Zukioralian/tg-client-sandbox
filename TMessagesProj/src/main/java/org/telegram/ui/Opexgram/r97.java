package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class r97 extends x2 {
    public static final Parcelable.Creator<r97> CREATOR = new ji3((byte) 24);
    public final ArrayList a;

    public r97(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.p(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
