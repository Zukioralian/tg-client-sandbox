package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class c51 extends x2 {
    public static final Parcelable.Creator<c51> CREATOR = new d50((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public c51(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        boolean z = (q96.c(str3) || q96.c(str4)) ? false : true;
        boolean z2 = !q96.c(str) && str3.length() == 0 && str4.length() == 0;
        if (z || z2) {
            return;
        }
        StringBuilder sb = new StringBuilder(str4.length() + str3.length() + str.length() + 31 + 19 + 69);
        of4.v(sb, "Either type: ", str, ", or requestType: ", str3);
        bq2.j(x93.k(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.b(parcel, 2, this.b);
        d09.b(parcel, 3, this.c);
        d09.l(parcel, 4, this.d);
        d09.l(parcel, 5, this.e);
        d09.l(parcel, 6, this.f);
        d09.s(parcel, r);
    }
}
