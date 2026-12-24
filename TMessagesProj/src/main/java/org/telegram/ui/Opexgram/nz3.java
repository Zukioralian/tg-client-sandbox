package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class nz3 extends View.BaseSavedState {
    public static final Parcelable.Creator<nz3> CREATOR = new ji3((byte) 4);
    public int a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return rq5.p(this.a, "}", sb);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
    public nz3(android.os.Parcel parcel) {
        super(parcel);
    }

}
