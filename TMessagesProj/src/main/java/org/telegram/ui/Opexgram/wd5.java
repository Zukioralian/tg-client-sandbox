package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum wd5 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<wd5> CREATOR = new yi7((byte) 5);
    public final String a;

    wd5(String str) {
        this.a = str;
    }

    public static wd5 a(String str) {
        try {
        for (wd5 wd5Var : values()) {
            if (str.equals(wd5Var.a)) {
                return wd5Var;
            }
        }
        throw new vd5(x93.j("Resident key requirement ", str, " not supported"));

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
