package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

public final class zp extends cq {
    public static final Parcelable.Creator<zp> CREATOR = new vn8((byte) 14);
    public final jk8 a;
    public final jk8 b;
    public final jk8 c;
    public final jk8 d;
    public final jk8 e;

    public zp(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        vy8.h(bArr);
        jk8 o = jk8.o(bArr.length, bArr);
        vy8.h(bArr2);
        jk8 o2 = jk8.o(bArr2.length, bArr2);
        vy8.h(bArr3);
        jk8 o3 = jk8.o(bArr3.length, bArr3);
        vy8.h(bArr4);
        jk8 o4 = jk8.o(bArr4.length, bArr4);
        jk8 o5 = bArr5 == null ? null : jk8.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", xv7.b(this.b.p()));
            jSONObject.put("authenticatorData", xv7.b(this.c.p()));
            jSONObject.put("signature", xv7.b(this.d.p()));
            jk8 jk8Var = this.e;
            if (jk8Var != null) {
                jSONObject.put("userHandle", xv7.b(jk8Var == null ? null : jk8Var.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            le6.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zp)) {
            return false;
        }
        zp zpVar = (zp) obj;
        return rx8.a(this.a, zpVar.a) && rx8.a(this.b, zpVar.b) && rx8.a(this.c, zpVar.c) && rx8.a(this.d, zpVar.d) && rx8.a(this.e, zpVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        pw3 pw3Var = new pw3(getClass().getSimpleName(), (byte) 19);
        og8 og8Var = fh8.d;
        byte[] p = this.a.p();
        pw3Var.x(og8Var.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        pw3Var.x(og8Var.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        pw3Var.x(og8Var.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        pw3Var.x(og8Var.c(p4.length, p4), "signature");
        jk8 jk8Var = this.e;
        byte[] p5 = jk8Var == null ? null : jk8Var.p();
        if (p5 != null) {
            pw3Var.x(og8Var.c(p5.length, p5), "userHandle");
        }
        return pw3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.c(parcel, 2, this.a.p());
        d09.c(parcel, 3, this.b.p());
        d09.c(parcel, 4, this.c.p());
        d09.c(parcel, 5, this.d.p());
        jk8 jk8Var = this.e;
        d09.c(parcel, 6, jk8Var == null ? null : jk8Var.p());
        d09.s(parcel, r);
    }
}
