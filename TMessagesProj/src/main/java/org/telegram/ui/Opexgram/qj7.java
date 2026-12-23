package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class qj7 extends x2 {
    public static final Parcelable.Creator<qj7> CREATOR = new yi7((byte) 6);
    public final bj7 a;
    public final bj7 b;

    public qj7(bj7 bj7Var, bj7 bj7Var2) {
        this.a = bj7Var;
        this.b = bj7Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj7)) {
            return false;
        }
        qj7 qj7Var = (qj7) obj;
        return ua0.d(this.a, qj7Var.a) && ua0.d(this.b, qj7Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.k(parcel, 3, this.b, i);
        d09.s(parcel, r);
    }
}
