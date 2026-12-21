package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class r55 extends x2 {
    public static final Parcelable.Creator<r55> CREATOR = new ke7((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public r55(String str, String str2, String str3) {
        vy8.h(str);
        this.a = str;
        vy8.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r55)) {
            return false;
        }
        r55 r55Var = (r55) obj;
        return rx8.a(this.a, r55Var.a) && rx8.a(this.b, r55Var.b) && rx8.a(this.c, r55Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PublicKeyCredentialRpEntity{\n id='");
        sb.append(this.a);
        sb.append("', \n name='");
        sb.append(this.b);
        sb.append("', \n icon='");
        return w80.m(sb, this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.l(parcel, 4, this.c);
        d09.s(parcel, r);
    }
}
