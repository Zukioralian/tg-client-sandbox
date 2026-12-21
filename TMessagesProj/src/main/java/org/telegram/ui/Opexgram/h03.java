package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class h03 extends x2 implements oe5 {
    public static final Parcelable.Creator<h03> CREATOR = new ke7((byte) 3);
    public final Status a;
    public final i03 b;

    public h03(Status status, i03 i03Var) {
        this.a = status;
        this.b = i03Var;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.k(parcel, 2, this.b, i);
        d09.s(parcel, r);
    }
}
