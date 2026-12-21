package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class i22 implements Parcelable {
    public static final Parcelable.Creator<i22> CREATOR = new d50((byte) 18);
    public String a;
    public int b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
    }
}
