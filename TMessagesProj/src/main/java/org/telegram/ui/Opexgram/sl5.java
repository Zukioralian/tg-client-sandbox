package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class sl5 extends u0 {
    public static final Parcelable.Creator<sl5> CREATOR = new t0((byte) 2);
    public boolean c;

    public sl5(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.c + "}";
    }

    @Override // u0, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.c));
    }
}
