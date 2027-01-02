package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public enum t55 implements Parcelable {
    PUBLIC_KEY;

    public static final Parcelable.Creator<t55> CREATOR = new yi7((byte) 1);

    public static t55 a(String str) {
        try {
        for (t55 t55Var : values()) {
            t55Var.getClass();
            if (str.equals("public-key")) {
                return t55Var;
            }
        }
        throw new s55(x93.j("PublicKeyCredentialType ", str, " not supported"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return "public-key";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
