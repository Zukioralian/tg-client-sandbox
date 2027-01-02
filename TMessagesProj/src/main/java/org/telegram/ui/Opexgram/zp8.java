package org.telegram.ui.Opexgram;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class zp8 {
    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }
}
