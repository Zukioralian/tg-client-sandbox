package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;


import androidx.recyclerview.widget.RecyclerView;
public final class u95 extends u0 {
    public static final Parcelable.Creator<u95> CREATOR = new t0((byte) 1);
    public Parcelable c;

    public u95(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readParcelable(classLoader == null ? RecyclerView.LayoutManager.class.getClassLoader() : classLoader);
    }

    @Override // u0, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.c, 0);
    }
}
