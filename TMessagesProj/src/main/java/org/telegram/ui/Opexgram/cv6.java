package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class cv6 extends x2 {
    public final int a;
    public final int b;
    public final int c;
    public static final y03 d = new y03("VideoInfo", null);
    public static final Parcelable.Creator<cv6> CREATOR = new py7((byte) 11);

    public cv6(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv6)) {
            return false;
        }
        cv6 cv6Var = (cv6) obj;
        return this.b == cv6Var.b && this.a == cv6Var.a && this.c == cv6Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
