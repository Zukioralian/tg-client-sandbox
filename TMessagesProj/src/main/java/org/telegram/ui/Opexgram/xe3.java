package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class xe3 extends x2 {
    public static final Parcelable.Creator<xe3> CREATOR = new vp7((byte) 14);
    public String a;
    public String b;
    public int c;
    public String d;
    public we3 e;
    public int f;
    public ArrayList h;
    public int l;
    public long n;
    public boolean p;

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.a)) {
                jSONObject.put("id", this.a);
            }
            if (!TextUtils.isEmpty(this.b)) {
                jSONObject.put("entity", this.b);
            }
            switch (this.c) {
                case 1:
                    jSONObject.put("queueType", "ALBUM");
                    break;
                case 2:
                    jSONObject.put("queueType", "PLAYLIST");
                    break;
                case 3:
                    jSONObject.put("queueType", "AUDIOBOOK");
                    break;
                case 4:
                    jSONObject.put("queueType", "RADIO_STATION");
                    break;
                case 5:
                    jSONObject.put("queueType", "PODCAST_SERIES");
                    break;
                case 6:
                    jSONObject.put("queueType", "TV_SERIES");
                    break;
                case 7:
                    jSONObject.put("queueType", "VIDEO_PLAYLIST");
                    break;
                case 8:
                    jSONObject.put("queueType", "LIVE_TV");
                    break;
                case 9:
                    jSONObject.put("queueType", "MOVIE");
                    break;
            }
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.put("name", this.d);
            }
            we3 we3Var = this.e;
            if (we3Var != null) {
                jSONObject.put("containerMetadata", we3Var.b());
            }
            String b = iv8.b(Integer.valueOf(this.f));
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            ArrayList arrayList = this.h;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    jSONArray.put(((ye3) obj).c());
                }
                jSONObject.put("items", jSONArray);
            }
            jSONObject.put("startIndex", this.l);
            long j = this.n;
            if (j != -1) {
                Pattern pattern = ua0.a;
                jSONObject.put("startTime", j / 1000.0d);
            }
            jSONObject.put("shuffle", this.p);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe3)) {
            return false;
        }
        xe3 xe3Var = (xe3) obj;
        return TextUtils.equals(this.a, xe3Var.a) && TextUtils.equals(this.b, xe3Var.b) && this.c == xe3Var.c && TextUtils.equals(this.d, xe3Var.d) && rx8.a(this.e, xe3Var.e) && this.f == xe3Var.f && rx8.a(this.h, xe3Var.h) && this.l == xe3Var.l && this.n == xe3Var.n && this.p == xe3Var.p;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c), this.d, this.e, Integer.valueOf(this.f), this.h, Integer.valueOf(this.l), Long.valueOf(this.n), Boolean.valueOf(this.p)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        int i2 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        d09.l(parcel, 5, this.d);
        d09.k(parcel, 6, this.e, i);
        int i3 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i3);
        ArrayList arrayList = this.h;
        d09.p(parcel, 8, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        int i4 = this.l;
        d09.q(parcel, 9, 4);
        parcel.writeInt(i4);
        long j = this.n;
        d09.q(parcel, 10, 8);
        parcel.writeLong(j);
        boolean z = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.s(parcel, r);
    }
}
