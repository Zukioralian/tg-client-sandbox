package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class xt1 extends x2 {
    public static final Parcelable.Creator<xt1> CREATOR = new up9((byte) 13);
    public final String a;

    public xt1(String str) {
        vy8.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xt1) {
            return this.a.equals(((xt1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return w80.m(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.s(parcel, r);
    }
}
