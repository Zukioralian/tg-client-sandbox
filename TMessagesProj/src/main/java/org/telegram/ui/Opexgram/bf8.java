package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class bf8 extends x2 implements nn3 {
    public static final Parcelable.Creator<bf8> CREATOR = new z68((byte) 7);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public bf8(int i, String str, String str2, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = bArr;
        this.d = str2;
    }

    public final String toString() {
        byte[] bArr = this.c;
        String obj = (bArr == null ? "null" : Integer.valueOf(bArr.length)).toString();
        StringBuilder sb = new StringBuilder("MessageEventParcelable[");
        sb.append(this.a);
        sb.append(",");
        sb.append(this.b);
        sb.append(", size=");
        return w80.m(sb, obj, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 3, this.b);
        d09.c(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.s(parcel, r);
    }
}
