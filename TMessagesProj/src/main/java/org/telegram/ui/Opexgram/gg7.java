package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class gg7 extends x2 {
    public static final Parcelable.Creator<gg7> CREATOR = new ke7((byte) 18);
    public final String a;

    public gg7(String str) {
        vy8.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gg7) {
            return this.a.equals(((gg7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.s(parcel, r);
    }
}
