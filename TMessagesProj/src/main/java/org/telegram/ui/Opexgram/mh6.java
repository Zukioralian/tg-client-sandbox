package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class mh6 extends x2 {
    public static final Parcelable.Creator<mh6> CREATOR = new yi7((byte) 9);
    public final kh6 a;
    public final String b;

    static {
        new mh6("supported", null);
        new mh6("not-supported", null);
    }

    public mh6(String str, String str2) {
        vy8.h(str);
        try { if (false) OpexgramThrow.declare(lh6.class);
            this.a = kh6.a(str);
            this.b = str2;
        } catch (lh6 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mh6)) {
            return false;
        }
        mh6 mh6Var = (mh6) obj;
        return a59.a(this.a, mh6Var.a) && a59.a(this.b, mh6Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a.a);
        d09.l(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
