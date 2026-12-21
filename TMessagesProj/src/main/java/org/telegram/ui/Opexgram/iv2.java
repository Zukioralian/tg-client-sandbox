package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class iv2 implements Parcelable {
    public static final Parcelable.Creator<iv2> CREATOR = new d50((byte) 24);
    public int a;
    public int b;
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
