package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class u0 implements Parcelable {
    public final Parcelable a;
    public static final s0 b = new s0();
    public static final Parcelable.Creator<u0> CREATOR = new t0((byte) (0));

    public u0(Parcelable parcelable) {
        if (parcelable != null) {
            this.a = parcelable == b ? null : parcelable;
        } else {
            bq2.j("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
    }

    public u0() {
        this.a = null;
    }

    public u0(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.a = readParcelable == null ? b : readParcelable;
    }
}
