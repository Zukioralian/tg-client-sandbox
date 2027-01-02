package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum ys6 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_REQUIRED("required"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_PREFERRED("preferred"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<ys6> CREATOR = new yi7((byte) 21);
    public final String a;

    ys6(String str) {
        this.a = str;
    }

    public static ys6 a(String str) {
        try {
        for (ys6 ys6Var : values()) {
            if (str.equals(ys6Var.a)) {
                return ys6Var;
            }
        }
        throw new tl7(x93.j("User verification requirement ", str, " not supported"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
