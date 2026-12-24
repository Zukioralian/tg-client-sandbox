package org.telegram.ui.Opexgram;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;

public final class le7 extends x2 {
    public static final Parcelable.Creator<le7> CREATOR = new vp7((byte) (4));
    public final PointF[] a;
    public final int b;

    public le7(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.o(parcel, 2, this.a, i);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.s(parcel, r);
    }
}
