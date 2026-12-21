package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class jp9 extends x2 {
    public static final Parcelable.Creator<jp9> CREATOR = new up9((byte) 7);
    public final boolean a;

    public jp9(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jp9) && this.a == ((jp9) obj).a;
    }

    public final int hashCode() {
        return this.a ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.s(parcel, r);
    }
}
