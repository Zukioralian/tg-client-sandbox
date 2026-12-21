package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

public final class se9 extends x2 implements oe5 {
    public static final Parcelable.Creator<se9> CREATOR = new t99((byte) 14);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override // oe5
    public final Status g() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.p(parcel, 2, this.b);
        d09.m(parcel, 3, this.c);
        d09.s(parcel, r);
    }
}
