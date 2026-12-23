package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class u55 extends x2 {
    public static final Parcelable.Creator<u55> CREATOR = new yi7((byte) 2);
    public final jk8 a;
    public final String b;
    public final String c;
    public final String d;

    public u55(String str, byte[] bArr, String str2, String str3) {
        vy8.h(bArr);
        this.a = jk8.o(bArr.length, bArr);
        vy8.h(str);
        this.b = str;
        this.c = str2;
        vy8.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u55)) {
            return false;
        }
        u55 u55Var = (u55) obj;
        return rx8.a(this.a, u55Var.a) && rx8.a(this.b, u55Var.b) && rx8.a(this.c, u55Var.c) && rx8.a(this.d, u55Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        StringBuilder m = yz4.m("PublicKeyCredentialUserEntity{\n id=", xv7.b(this.a.p()), ", \n name='");
        m.append(this.b);
        m.append("', \n icon='");
        m.append(this.c);
        m.append("', \n displayName='");
        return w80.m(m, this.d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.c(parcel, 2, this.a.p());
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.s(parcel, r);
    }
}
