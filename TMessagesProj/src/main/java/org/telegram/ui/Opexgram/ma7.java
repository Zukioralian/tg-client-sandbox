package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class ma7 extends x2 implements oe5 {
    public static final Parcelable.Creator<ma7> CREATOR = new na7((byte) 2);
    public final int a;
    public final int b;
    public final Intent c;

    public ma7(int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
    }

    @Override // oe5
    public final Status g() {
        return this.b == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.k(parcel, 3, this.c, i);
        d09.s(parcel, r);
    }
}
