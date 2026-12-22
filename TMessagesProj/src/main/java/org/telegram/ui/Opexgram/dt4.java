package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

public final class dt4 extends x2 {
    public static final Parcelable.Creator<dt4> CREATOR = new ke7((byte) 4);
    public String a;
    public ga0 b;
    public UserAddress c;
    public nt4 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle l;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.k(parcel, 2, this.b, i);
        d09.k(parcel, 3, this.c, i);
        d09.k(parcel, 4, this.d, i);
        d09.l(parcel, 5, this.e);
        d09.b(parcel, 6, this.f);
        d09.l(parcel, 7, this.h);
        d09.b(parcel, 8, this.l);
        d09.s(parcel, r);
    }
}
