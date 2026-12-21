package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class ef7 extends x2 {
    public static final Parcelable.Creator<ef7> CREATOR = new ke7((byte) 11);
    public final long a;

    public ef7(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ef7) && this.a == ((ef7) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        d09.s(parcel, r);
    }
}
