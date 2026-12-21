package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class gu0 extends x2 {
    public static final Parcelable.Creator<gu0> CREATOR = new ji3((byte) 28);
    public final int a;
    public final String b;

    public gu0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gu0)) {
            return false;
        }
        gu0 gu0Var = (gu0) obj;
        return gu0Var.a == this.a && rx8.a(gu0Var.b, this.b);
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        int length = String.valueOf(i).length();
        String str = this.b;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 2, this.b);
        d09.s(parcel, r);
    }
}
