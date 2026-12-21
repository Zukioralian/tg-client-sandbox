package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class q6 extends x2 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final y03 f = new y03("AdBreakStatus", null);
    public static final Parcelable.Creator<q6> CREATOR = new vp7((byte) 8);

    public q6(long j, long j2, String str, String str2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q6)) {
            return false;
        }
        q6 q6Var = (q6) obj;
        return this.a == q6Var.a && this.b == q6Var.b && ua0.d(this.c, q6Var.c) && ua0.d(this.d, q6Var.d) && this.e == q6Var.e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        d09.s(parcel, r);
    }
}
