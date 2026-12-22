package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;

public final class n48 extends x2 {
    public static final Parcelable.Creator<n48> CREATOR = new py7((byte) 24);
    public final int a;
    public final ConnectionConfiguration[] b;

    public n48(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        d09.o(parcel, 3, this.b, i);
        d09.s(parcel, r);
    }
}
