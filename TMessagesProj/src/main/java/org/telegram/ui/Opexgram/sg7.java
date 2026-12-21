package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class sg7 extends x2 {
    public static final Parcelable.Creator<sg7> CREATOR = new ke7((byte) 19);
    public final jk8 a;
    public final jk8 b;
    public final jk8 c;
    public final int d;

    public sg7(jk8 jk8Var, jk8 jk8Var2, jk8 jk8Var3, int i) {
        this.a = jk8Var;
        this.b = jk8Var2;
        this.c = jk8Var3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sg7)) {
            return false;
        }
        sg7 sg7Var = (sg7) obj;
        return rx8.a(this.a, sg7Var.a) && rx8.a(this.b, sg7Var.b) && rx8.a(this.c, sg7Var.c) && this.d == sg7Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        jk8 jk8Var = this.a;
        String b = xv7.b(jk8Var == null ? null : jk8Var.p());
        jk8 jk8Var2 = this.b;
        String b2 = xv7.b(jk8Var2 == null ? null : jk8Var2.p());
        jk8 jk8Var3 = this.c;
        String b3 = xv7.b(jk8Var3 != null ? jk8Var3.p() : null);
        StringBuilder s = rq5.s("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        s.append(b3);
        s.append(", getPinUvAuthProtocol=");
        return rq5.p(this.d, "}", s);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        jk8 jk8Var = this.a;
        d09.c(parcel, 1, jk8Var == null ? null : jk8Var.p());
        jk8 jk8Var2 = this.b;
        d09.c(parcel, 2, jk8Var2 == null ? null : jk8Var2.p());
        jk8 jk8Var3 = this.c;
        d09.c(parcel, 3, jk8Var3 != null ? jk8Var3.p() : null);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }
}
