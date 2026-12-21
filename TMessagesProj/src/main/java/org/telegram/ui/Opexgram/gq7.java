package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class gq7 extends x2 {
    public static final Parcelable.Creator<gq7> CREATOR = new vp7((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public gq7(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gq7) {
            gq7 gq7Var = (gq7) obj;
            if (this.a == gq7Var.a && this.b == gq7Var.b && this.c == gq7Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectForDebugParcelable[skipPersistentStorage: ");
        sb.append(this.a);
        sb.append(",collectForDebugStartTimeMillis: ");
        sb.append(this.b);
        sb.append(",collectForDebugExpiryTimeMillis: ");
        return x93.i(this.c, "]", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        d09.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        d09.s(parcel, r);
    }
}
