package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public class se5 implements Parcelable {
    public static final Parcelable.Creator<se5> CREATOR = new ji3((byte) (18));
    public zh2 a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            zh2 zh2Var = this.a;
            if (zh2Var == null) {
                zh2Var = new re5(this);
                this.a = zh2Var;
            }
            parcel.writeStrongBinder(zh2Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
