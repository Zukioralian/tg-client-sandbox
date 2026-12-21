package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class pf7 extends x2 {
    public static final Parcelable.Creator<pf7> CREATOR = new ke7((byte) 14);
    public final boolean a;

    public pf7(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pf7) && this.a == ((pf7) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.s(parcel, r);
    }
}
