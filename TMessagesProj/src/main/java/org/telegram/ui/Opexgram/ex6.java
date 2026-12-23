package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ex6 extends u0 {
    public static final Parcelable.Creator<ex6> CREATOR = new t0((byte) 4);

    public ex6(Parcelable parcelable) {
        super(parcelable);
        this.e = ex6.class.getClassLoader();
    }
    public int c;
    public Parcelable d;
    public final ClassLoader e;

    public ex6(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? ex6.class.getClassLoader() : classLoader;
        this.c = parcel.readInt();
        this.d = parcel.readParcelable(classLoader);
        this.e = classLoader;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return rq5.p(this.c, "}", sb);
    }

    @Override // u0, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.c);
        parcel.writeParcelable(this.d, i);
    }
}
