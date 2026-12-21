package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class n22 implements Parcelable {
    public static final Parcelable.Creator<n22> CREATOR = new d50((byte) 19);
    public ArrayList a;
    public ArrayList b;
    public ys[] c;
    public int d;
    public String e;
    public ArrayList f;
    public ArrayList h;
    public ArrayList l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.a);
        parcel.writeStringList(this.b);
        parcel.writeTypedArray(this.c, i);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeStringList(this.f);
        parcel.writeTypedList(this.h);
        parcel.writeTypedList(this.l);
    }
}
