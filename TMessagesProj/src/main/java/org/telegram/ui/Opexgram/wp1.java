package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

public enum wp1 implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);

    public static final Parcelable.Creator<wp1> CREATOR = new up9((byte) 9);
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    wp1(int i) {
        this.a = (byte) i;
    }

    public static wp1 a(int i) {
        try {
        for (wp1 wp1Var : values()) {
            if (i == wp1Var.a) {
                return wp1Var;
            }
        }
        Locale locale = Locale.US;
        throw new vp1(nv1.j(i, "Error code ", " is not supported"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
