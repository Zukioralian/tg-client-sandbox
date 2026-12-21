package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import java.util.Arrays;

public final class nv extends x2 {
    public static final Parcelable.Creator<nv> CREATOR = new na7((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public nv(boolean z, byte[] bArr, String str) {
        if (z) {
            vy8.h(bArr);
            vy8.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv)) {
            return false;
        }
        nv nvVar = (nv) obj;
        return this.a == nvVar.a && Arrays.equals(this.b, nvVar.b) && Objects.equals(this.c, nvVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(new Object[]{Boolean.valueOf(this.a), this.c}) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.c(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
