package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum kh6 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PRESENT("present"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORTED("supported"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED("not-supported");

    public static final Parcelable.Creator<kh6> CREATOR = new yi7((byte) 8);
    public final String a;

    kh6(String str) {
        this.a = str;
    }

    public static kh6 a(String str) {
        try {
        for (kh6 kh6Var : values()) {
            if (str.equals(kh6Var.a)) {
                return kh6Var;
            }
        }
        throw new lh6(x93.j("TokenBindingStatus ", str, " not supported"));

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
