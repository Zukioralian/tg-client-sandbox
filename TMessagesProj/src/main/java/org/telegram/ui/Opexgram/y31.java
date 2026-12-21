package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

public final class y31 extends x2 {
    public static final Parcelable.Creator<y31> CREATOR = new d50((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public y31(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = resultReceiver;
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
        d09.k(parcel, 6, this.f, i);
        d09.s(parcel, r);
    }
}
