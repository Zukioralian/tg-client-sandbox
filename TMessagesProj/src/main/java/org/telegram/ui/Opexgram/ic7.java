package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

public final class ic7 extends x2 implements oe5 {
    public static final Parcelable.Creator<ic7> CREATOR = new na7((byte) 10);
    public final ArrayList a;
    public final String b;

    public ic7(ArrayList arrayList, String str) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // oe5
    public final Status g() {
        return this.b != null ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.n(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.s(parcel, r);
    }
}
