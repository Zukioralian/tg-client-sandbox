package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import org.json.JSONObject;

public final class ee3 extends x2 {
    public final MediaInfo a;
    public final xe3 b;
    public final Boolean c;
    public final long d;
    public final double e;
    public final long[] f;
    public String h;
    public final JSONObject l;
    public final String n;
    public final String p;
    public final String r;
    public final String s;
    public final long t;
    public static final y03 v = new y03("MediaLoadRequestData", null);
    public static final Parcelable.Creator<ee3> CREATOR = new vp7((byte) 9);

    public ee3(MediaInfo mediaInfo, xe3 xe3Var, Boolean bool, long j, double d, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j2) {
        this.a = mediaInfo;
        this.b = xe3Var;
        this.c = bool;
        this.d = j;
        this.e = d;
        this.f = jArr;
        this.l = jSONObject;
        this.n = str;
        this.p = str2;
        this.r = str3;
        this.s = str4;
        this.t = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee3)) {
            return false;
        }
        ee3 ee3Var = (ee3) obj;
        return zp2.a(this.l, ee3Var.l) && rx8.a(this.a, ee3Var.a) && rx8.a(this.b, ee3Var.b) && rx8.a(this.c, ee3Var.c) && this.d == ee3Var.d && this.e == ee3Var.e && Arrays.equals(this.f, ee3Var.f) && rx8.a(this.n, ee3Var.n) && rx8.a(this.p, ee3Var.p) && rx8.a(this.r, ee3Var.r) && rx8.a(this.s, ee3Var.s) && this.t == ee3Var.t;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Long.valueOf(this.d), Double.valueOf(this.e), this.f, String.valueOf(this.l), this.n, this.p, this.r, this.s, Long.valueOf(this.t)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.l;
        this.h = jSONObject == null ? null : jSONObject.toString();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.k(parcel, 3, this.b, i);
        d09.a(parcel, 4, this.c);
        d09.q(parcel, 5, 8);
        parcel.writeLong(this.d);
        d09.q(parcel, 6, 8);
        parcel.writeDouble(this.e);
        d09.j(parcel, 7, this.f);
        d09.l(parcel, 8, this.h);
        d09.l(parcel, 9, this.n);
        d09.l(parcel, 10, this.p);
        d09.l(parcel, 11, this.r);
        d09.l(parcel, 12, this.s);
        d09.q(parcel, 13, 8);
        parcel.writeLong(this.t);
        d09.s(parcel, r);
    }
}
