package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class bj7 extends x2 {
    public static final Parcelable.Creator<bj7> CREATOR = new yi7((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public bj7(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj7)) {
            return false;
        }
        bj7 bj7Var = (bj7) obj;
        return this.a == bj7Var.a && this.b == bj7Var.b && this.c == bj7Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        d09.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        d09.s(parcel, r);
    }
}
