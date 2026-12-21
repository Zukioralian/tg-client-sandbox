package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public final class o6 extends x2 {
    public static final Parcelable.Creator<o6> CREATOR = new na7((byte) 27);
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final String l;
    public final String n;
    public final long p;
    public final String r;
    public final nt6 s;
    public final JSONObject t;

    public o6(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, long j2, String str9, nt6 nt6Var) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.l = str7;
        this.n = str8;
        this.p = j2;
        this.r = str9;
        this.s = nt6Var;
        if (TextUtils.isEmpty(str6)) {
            this.t = new JSONObject();
            return;
        }
        try {
            this.t = new JSONObject(str6);
        } catch (JSONException e) {
            Locale locale = Locale.ROOT;
            Log.w("AdBreakClipInfo", "Error creating AdBreakClipInfo: " + e.getMessage());
            this.h = null;
            this.t = new JSONObject();
        }
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            long j = this.c;
            Pattern pattern = ua0.a;
            jSONObject.put("duration", j / 1000.0d);
            long j2 = this.p;
            if (j2 != -1) {
                jSONObject.put("whenSkippable", j2 / 1000.0d);
            }
            String str = this.l;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.e;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.b;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.d;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.t;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.n;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.r;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            nt6 nt6Var = this.s;
            if (nt6Var != null) {
                jSONObject.put("vastAdsRequest", nt6Var.b());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6)) {
            return false;
        }
        o6 o6Var = (o6) obj;
        return ua0.d(this.a, o6Var.a) && ua0.d(this.b, o6Var.b) && this.c == o6Var.c && ua0.d(this.d, o6Var.d) && ua0.d(this.e, o6Var.e) && ua0.d(this.f, o6Var.f) && ua0.d(this.h, o6Var.h) && ua0.d(this.l, o6Var.l) && ua0.d(this.n, o6Var.n) && this.p == o6Var.p && ua0.d(this.r, o6Var.r) && ua0.d(this.s, o6Var.s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Long.valueOf(this.c), this.d, this.e, this.f, this.h, this.l, this.n, Long.valueOf(this.p), this.r, this.s});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.l(parcel, 7, this.f);
        d09.l(parcel, 8, this.h);
        d09.l(parcel, 9, this.l);
        d09.l(parcel, 10, this.n);
        d09.q(parcel, 11, 8);
        parcel.writeLong(this.p);
        d09.l(parcel, 12, this.r);
        d09.k(parcel, 13, this.s, i);
        d09.s(parcel, r);
    }
}
