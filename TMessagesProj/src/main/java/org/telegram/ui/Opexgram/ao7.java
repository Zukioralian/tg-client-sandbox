package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class ao7 extends x2 implements mb0, mc0 {
    public static final Parcelable.Creator<ao7> CREATOR = new yi7((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public ao7(String str, String str2, String str3) {
        vy8.h(str);
        this.a = str;
        vy8.h(str2);
        this.b = str2;
        vy8.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ao7)) {
            return false;
        }
        ao7 ao7Var = (ao7) obj;
        return this.a.equals(ao7Var.a) && rx8.a(ao7Var.b, this.b) && rx8.a(ao7Var.c, this.c);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return w80.m(rq5.s("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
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
