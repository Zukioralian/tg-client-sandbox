package org.telegram.ui.Opexgram;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class tw7 {
    public static final /* synthetic */ int a = 0;

    static {
        tw7.class.getClassLoader();
    }

    public static void a(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
