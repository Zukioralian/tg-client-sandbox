package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class q55 extends x2 {
    public static final Parcelable.Creator<q55> CREATOR = new ke7((byte) 28);
    public final t55 a;
    public final y60 b;

    public q55(String str, int i) {
        vy8.h(str);
        try { if (false) OpexgramThrow.declare(s55.class);
            this.a = t55.a(str);
            try { if (false) OpexgramThrow.declare(x60.class);
                this.b = y60.a(i);
            } catch (x60 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (s55 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q55)) {
            return false;
        }
        q55 q55Var = (q55) obj;
        return this.a.equals(q55Var.a) && this.b.equals(q55Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return w80.l("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        this.a.getClass();
        d09.l(parcel, 2, "public-key");
        d09.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        d09.s(parcel, r);
    }
}
