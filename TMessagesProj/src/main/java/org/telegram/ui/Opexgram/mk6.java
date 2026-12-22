package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class mk6 extends u0 {
    public static final Parcelable.Creator<mk6> CREATOR = new t0((byte) 3);
    public int c;
    public boolean d;

    public mk6(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readInt();
        this.d = parcel.readInt() != 0;
    }

    @Override // u0, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d ? 1 : 0);
    }
}
