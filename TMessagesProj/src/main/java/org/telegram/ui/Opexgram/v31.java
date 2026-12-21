package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

public final class v31 extends x2 {
    public static final Parcelable.Creator<v31> CREATOR = new d50((byte) 10);
    public final PendingIntent a;
    public final a41 b;

    public v31(PendingIntent pendingIntent, a41 a41Var) {
        this.a = pendingIntent;
        this.b = a41Var;
        if (pendingIntent == null && a41Var == null) {
            bq2.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.k(parcel, 2, this.b, i);
        d09.s(parcel, r);
    }
}
