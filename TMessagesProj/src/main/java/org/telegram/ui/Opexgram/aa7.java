package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class aa7 extends x2 {
    public static final Parcelable.Creator<aa7> CREATOR = new ji3((byte) 26);
    public final List a;

    public aa7(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.h(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
