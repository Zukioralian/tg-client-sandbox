package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class g09 {
    public static zi5 a(byte[] bArr, Parcelable.Creator creator) {
        vy8.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        zi5 zi5Var = (zi5) creator.createFromParcel(obtain);
        obtain.recycle();
        return zi5Var;
    }
}
