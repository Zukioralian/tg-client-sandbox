package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class p6 extends x2 {
    public static final Parcelable.Creator<p6> CREATOR = new yi7((byte) 19);
    public final long a;
    public final String b;
    public final long c;
    public final boolean d;
    public final String[] e;
    public final boolean f;
    public final boolean h;

    public p6(long j, String str, long j2, boolean z, String[] strArr, boolean z2, boolean z3) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = z;
        this.e = strArr;
        this.f = z2;
        this.h = z3;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.b);
            long j = this.a;
            Pattern pattern = ua0.a;
            jSONObject.put("position", j / 1000.0d);
            jSONObject.put("isWatched", this.d);
            jSONObject.put("isEmbedded", this.f);
            jSONObject.put("duration", this.c / 1000.0d);
            jSONObject.put("expanded", this.h);
            String[] strArr = this.e;
            if (strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("breakClipIds", jSONArray);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6)) {
            return false;
        }
        p6 p6Var = (p6) obj;
        return ua0.d(this.b, p6Var.b) && this.a == p6Var.a && this.c == p6Var.c && this.d == p6Var.d && Arrays.equals(this.e, p6Var.e) && this.f == p6Var.f && this.h == p6Var.h;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.m(parcel, 6, this.e);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        d09.s(parcel, r);
    }
}
