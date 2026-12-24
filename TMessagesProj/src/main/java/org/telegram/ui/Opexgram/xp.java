package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

public final class xp extends x2 {
    public static final Parcelable.Creator<xp> CREATOR = new vp7((byte) 7);
    public final gt6 a;
    public final p88 b;
    public final yp c;
    public final em8 d;
    public final String e;

    public xp(gt6 gt6Var, p88 p88Var, yp ypVar, em8 em8Var, String str) {
        this.a = gt6Var;
        this.b = p88Var;
        this.c = ypVar;
        this.d = em8Var;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            yp ypVar = this.c;
            if (ypVar != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", ypVar.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            gt6 gt6Var = this.a;
            if (gt6Var != null) {
                jSONObject.put("uvm", gt6Var.b());
            }
            em8 em8Var = this.d;
            if (em8Var != null) {
                jSONObject.put("prf", em8Var.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            le6.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xp)) {
            return false;
        }
        xp xpVar = (xp) obj;
        return rx8.a(this.a, xpVar.a) && rx8.a(this.b, xpVar.b) && rx8.a(this.c, xpVar.c) && rx8.a(this.d, xpVar.d) && rx8.a(this.e, xpVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return x93.j("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.k(parcel, 2, this.b, i);
        d09.k(parcel, 3, this.c, i);
        d09.k(parcel, 4, this.d, i);
        d09.l(parcel, 5, this.e);
        d09.s(parcel, r);
    }
}
