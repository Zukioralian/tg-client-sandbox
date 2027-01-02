package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

public final class p55 extends x2 {
    public static final Parcelable.Creator<p55> CREATOR;
    public final t55 a;
    public final jk8 b;
    public final ArrayList c;

    static {
        as7.y(2, bo7.a, bo7.b);
        CREATOR = new ke7((byte) 27);
    }

    public p55(String str, byte[] bArr, ArrayList arrayList) {
        jk8 jk8Var = jk8.c;
        jk8 o = jk8.o(bArr.length, bArr);
        vy8.h(str);
        try { if (false) OpexgramThrow.declare(s55.class);
            this.a = t55.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (s55 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p55)) {
            return false;
        }
        p55 p55Var = (p55) obj;
        ArrayList arrayList = p55Var.c;
        if (!this.a.equals(p55Var.a) || !rx8.a(this.b, p55Var.b)) {
            return false;
        }
        ArrayList arrayList2 = this.c;
        return arrayList2 == null ? arrayList == null : arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = xv7.b(this.b.p());
        return w80.m(rq5.s("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        this.a.getClass();
        d09.l(parcel, 2, "public-key");
        d09.c(parcel, 3, this.b.p());
        d09.p(parcel, 4, this.c);
        d09.s(parcel, r);
    }
}
