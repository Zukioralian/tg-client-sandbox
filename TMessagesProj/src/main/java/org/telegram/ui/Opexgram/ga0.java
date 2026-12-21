package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

public final class ga0 extends x2 {
    public static final Parcelable.Creator<ga0> CREATOR = new py7((byte) 20);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        int i2 = this.d;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.k(parcel, 5, this.e, i);
        d09.s(parcel, r);
    }
}
