package org.telegram.ui.Opexgram;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class iq8 {
    public static void a(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
