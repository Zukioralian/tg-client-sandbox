package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class zg extends View.BaseSavedState {
    public static final Parcelable.Creator<zg> CREATOR = new d50((byte) 3);
    public boolean a;

    zg(Parcelable superState) {
        super(superState);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
    }
}
