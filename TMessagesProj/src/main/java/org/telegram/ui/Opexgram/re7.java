package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class re7 extends x2 {
    public static final Parcelable.Creator<re7> CREATOR = new yi7((byte) 16);
    public final String a;

    public re7(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof re7) {
            return ua0.d(this.a, ((re7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
