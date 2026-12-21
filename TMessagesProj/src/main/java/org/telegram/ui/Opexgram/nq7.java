package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class nq7 {
    public static final /* synthetic */ int a = 0;

    static {
        nq7.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
