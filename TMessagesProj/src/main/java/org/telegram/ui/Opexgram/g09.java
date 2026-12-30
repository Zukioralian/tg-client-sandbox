package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public abstract class g09 {
    public static <T extends Parcelable> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        vy8.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T zi5Var = creator.createFromParcel(obtain);
        obtain.recycle();
        return zi5Var;
    }
}
