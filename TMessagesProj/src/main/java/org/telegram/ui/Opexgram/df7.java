package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

public final class df7 extends x2 {
    public static final Parcelable.Creator<df7> CREATOR = new ke7((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public gi d;
    public int e;
    public qj7 f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof df7)) {
            return false;
        }
        df7 df7Var = (df7) obj;
        if (this.a == df7Var.a && this.b == df7Var.b && this.c == df7Var.c && ua0.d(this.d, df7Var.d) && this.e == df7Var.e) {
            qj7 qj7Var = this.f;
            if (ua0.d(qj7Var, qj7Var) && this.h == df7Var.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Double.valueOf(this.h)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        double d = this.a;
        d09.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        d09.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.k(parcel, 5, this.d, i);
        int i3 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i3);
        d09.k(parcel, 7, this.f, i);
        double d2 = this.h;
        d09.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        d09.s(parcel, r);
    }
}
