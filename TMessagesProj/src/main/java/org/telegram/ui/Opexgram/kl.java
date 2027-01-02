package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum kl implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM("platform"),
    /* JADX INFO: Fake field, exist only in values array */
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<kl> CREATOR = new na7((byte) 26);
    public final String a;

    kl(String str) {
        this.a = str;
    }

    public static kl a(String str) {
        try {
        for (kl klVar : values()) {
            if (str.equals(klVar.a)) {
                return klVar;
            }
        }
        throw new jl(x93.j("Attachment ", str, " not supported"));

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
