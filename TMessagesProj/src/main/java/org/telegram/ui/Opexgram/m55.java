package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class m55 extends x2 {
    public static final Parcelable.Creator<m55> CREATOR = new ke7((byte) 24);
    public final String a;
    public final String b;
    public final jk8 c;
    public final aq d;
    public final zp e;
    public final bq f;
    public final xp h;
    public final String l;

    public m55(String str, String str2, byte[] bArr, aq aqVar, zp zpVar, bq bqVar, xp xpVar, String str3) {
        jk8 o = bArr == null ? null : jk8.o(bArr.length, bArr);
        boolean z = false;
        vy8.a("Must provide a response object.", (aqVar != null && zpVar == null && bqVar == null) || (aqVar == null && zpVar != null && bqVar == null) || (aqVar == null && zpVar == null && bqVar != null));
        if (bqVar != null || (str != null && o != null)) {
            z = true;
        }
        vy8.a("Must provide id and rawId if not an error response.", z);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = aqVar;
        this.e = zpVar;
        this.f = bqVar;
        this.h = xpVar;
        this.l = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m55)) {
            return false;
        }
        m55 m55Var = (m55) obj;
        return rx8.a(this.a, m55Var.a) && rx8.a(this.b, m55Var.b) && rx8.a(this.c, m55Var.c) && rx8.a(this.d, m55Var.d) && rx8.a(this.e, m55Var.e) && rx8.a(this.f, m55Var.f) && rx8.a(this.h, m55Var.h) && rx8.a(this.l, m55Var.l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.l});
    }

    public final String toString() {
        jk8 jk8Var = this.c;
        String b = xv7.b(jk8Var == null ? null : jk8Var.p());
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder s = rq5.s("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        of4.v(s, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        of4.v(s, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        s.append(valueOf4);
        s.append(", \n authenticatorAttachment='");
        s.append(this.l);
        s.append("'}");
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        hs8.a.a();
        throw null;
    }
}
