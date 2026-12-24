package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class mf7 extends x2 {
    public static final Parcelable.Creator<mf7> CREATOR = new ke7((byte) (12));
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public mf7(long j, int i, int i2, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mf7) {
            mf7 mf7Var = (mf7) obj;
            if (this.a == mf7Var.a && this.b == mf7Var.b && this.c == mf7Var.c && this.d == mf7Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder s = xu0.s("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        s.append(this.d);
        s.append(" system time ms: ");
        s.append(this.c);
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        d09.s(parcel, r);
    }
}
