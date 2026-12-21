package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class t0 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ t0(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return u0.b;
                }
                le6.f("superState must be null");
                return null;
            case 1:
                return new u95(parcel, classLoader);
            case 2:
                return new sl5(parcel, classLoader);
            case 3:
                return new mk6(parcel, classLoader);
            default:
                return new ex6(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u0[i];
            case 1:
                return new u95[i];
            case 2:
                return new sl5[i];
            case 3:
                return new mk6[i];
            default:
                return new ex6[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return u0.b;
                }
                le6.f("superState must be null");
                return null;
            case 1:
                return new u95(parcel, null);
            case 2:
                return new sl5(parcel, null);
            case 3:
                return new mk6(parcel, null);
            default:
                return new ex6(parcel, null);
        }
    }
}
