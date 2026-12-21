package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

public final class sr5 extends x2 {
    public static final Parcelable.Creator<sr5> CREATOR = new py7((byte) 6);
    public final ee3 a;
    public String b;
    public final JSONObject c;

    public sr5(ee3 ee3Var, JSONObject jSONObject) {
        this.a = ee3Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr5)) {
            return false;
        }
        sr5 sr5Var = (sr5) obj;
        if (zp2.a(this.c, sr5Var.c)) {
            return rx8.a(this.a, sr5Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.c;
        this.b = jSONObject == null ? null : jSONObject.toString();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.l(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
