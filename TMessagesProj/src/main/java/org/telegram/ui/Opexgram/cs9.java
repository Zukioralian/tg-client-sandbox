package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class cs9 extends x2 {
    public static final Parcelable.Creator<cs9> CREATOR = new ke7((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public cs9(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cs9)) {
            return false;
        }
        cs9 cs9Var = (cs9) obj;
        return this.a == cs9Var.a && this.b == cs9Var.b && this.c == cs9Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.s(parcel, r);
    }
}
