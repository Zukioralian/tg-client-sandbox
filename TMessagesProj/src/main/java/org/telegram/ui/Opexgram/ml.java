package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum ml implements Parcelable {
    NONE("none"),
    /* JADX INFO: Fake field, exist only in values array */
    INDIRECT("indirect"),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECT("direct");

    public static final Parcelable.Creator<ml> CREATOR = new yi7((byte) 10);
    public final String a;

    ml(String str) {
        this.a = str;
    }

    public static ml a(String str) {
        try {
        for (ml mlVar : values()) {
            if (str.equals(mlVar.a)) {
                return mlVar;
            }
        }
        throw new ll(x93.j("Attestation conveyance preference ", str, " not supported"));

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
