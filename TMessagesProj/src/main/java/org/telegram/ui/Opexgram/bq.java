package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class bq extends cq {
    public static final Parcelable.Creator<bq> CREATOR = new vn8((byte) 27);
    public final wp1 a;
    public final String b;
    public final int c;

    public bq(int i, int i2, String str) {
        try { if (false) OpexgramThrow.declare(vp1.class);
            this.a = wp1.a(i);
            this.b = str;
            this.c = i2;
        } catch (vp1 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bq)) {
            return false;
        }
        bq bqVar = (bq) obj;
        return rx8.a(this.a, bqVar.a) && rx8.a(this.b, bqVar.b) && rx8.a(Integer.valueOf(this.c), Integer.valueOf(bqVar.c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        pw3 pw3Var = new pw3(getClass().getSimpleName(), (byte) 19);
        String valueOf = String.valueOf((int) this.a.a);
        dm7 dm7Var = new dm7((byte) 18);
        ((pw3) pw3Var.d).d = dm7Var;
        pw3Var.d = dm7Var;
        dm7Var.c = valueOf;
        dm7Var.b = "errorCode";
        String str = this.b;
        if (str != null) {
            pw3Var.x(str, "errorMessage");
        }
        return pw3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        byte b = this.a.a;
        d09.q(parcel, 2, 4);
        parcel.writeInt(b);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.s(parcel, r);
    }
}
