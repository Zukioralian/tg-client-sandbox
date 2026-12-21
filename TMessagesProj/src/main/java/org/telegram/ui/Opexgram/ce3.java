package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class ce3 extends x2 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final y03 e = new y03("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<ce3> CREATOR = new vp7((byte) 1);

    public ce3(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce3)) {
            return false;
        }
        ce3 ce3Var = (ce3) obj;
        return this.a == ce3Var.a && this.b == ce3Var.b && this.c == ce3Var.c && this.d == ce3Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.s(parcel, r);
    }
}
