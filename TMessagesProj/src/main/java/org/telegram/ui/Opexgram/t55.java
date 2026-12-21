package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class t55 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    t55 EF5;
    public static final /* synthetic */ t55[] a = {new t55("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<t55> CREATOR = new yi7((byte) 1);

    public static t55 a(String str) {
        for (t55 t55Var : values()) {
            t55Var.getClass();
            if (str.equals("public-key")) {
                return t55Var;
            }
        }
        throw new s55(x93.j("PublicKeyCredentialType ", str, " not supported"));
    }

    public static t55 valueOf(String str) {
        return (t55) Enum.valueOf(t55.class, str);
    }

    public static t55[] values() {
        return (t55[]) a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
