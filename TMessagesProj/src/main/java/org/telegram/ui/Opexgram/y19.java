package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class y19 extends x2 {
    public static final Parcelable.Creator<y19> CREATOR = new vn8((byte) 28);
    public final String a;
    public final nm9 b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
    }

    public y19(String str, nm9 nm9Var, int i, byte[] bArr) {
        String[] tags = kj9.a;
        boolean valid = i == -1 || (i >= 0 && i < tags.length && tags[i] != null);
        vy8.a("Invalid section type " + i, valid);
        this.a = str;
        this.b = nm9Var;
        this.c = i;
        this.d = bArr;
        if (i != -1) {
            String tag = (i >= 0 && i < tags.length) ? tags[i] : null;
            if (tag == null) {
                throw new IllegalArgumentException("Invalid section type " + i);
            }
        }
        if (str != null && bArr != null) {
            throw new IllegalArgumentException("Both content and blobContent set");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.k(parcel, 3, this.b, i);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.c(parcel, 5, this.d);
        d09.s(parcel, r);
    }
}
