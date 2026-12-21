package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public final class xm9 extends x2 {
    public static final Parcelable.Creator<xm9> CREATOR = new t99((byte) 27);
    public final ArrayList a;

    public xm9(ArrayList arrayList) {
        vy8.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xm9)) {
            return false;
        }
        ArrayList arrayList = ((xm9) obj).a;
        ArrayList arrayList2 = this.a;
        return arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.p(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
