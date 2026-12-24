package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class qf8 extends x2 implements oe5 {
    public static final Parcelable.Creator<qf8> CREATOR = new z68((byte) 22);
    public final Status a;

    public qf8(Status status) {
        this.a = status;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
