package org.telegram.ui.Opexgram;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

public final class oe6 extends x2 {
    public static final Parcelable.Creator<oe6> CREATOR = new py7((byte) (8));
    public float a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int l;
    public String n;
    public int p;
    public int r;
    public String s;
    public JSONObject t;

    public oe6(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, String str2) {
        this.a = f;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.h = i6;
        this.l = i7;
        this.n = str;
        this.p = i8;
        this.r = i9;
        this.s = str2;
        if (str2 == null) {
            this.t = null;
            return;
        }
        try {
            this.t = new JSONObject(this.s);
        } catch (JSONException unused) {
            this.t = null;
            this.s = null;
        }
    }

    public static final int c(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static final String d(int i) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fontScale", this.a);
            int i = this.b;
            if (i != 0) {
                jSONObject.put("foregroundColor", d(i));
            }
            int i2 = this.c;
            if (i2 != 0) {
                jSONObject.put("backgroundColor", d(i2));
            }
            int i3 = this.d;
            if (i3 == 0) {
                jSONObject.put("edgeType", "NONE");
            } else if (i3 == 1) {
                jSONObject.put("edgeType", "OUTLINE");
            } else if (i3 == 2) {
                jSONObject.put("edgeType", "DROP_SHADOW");
            } else if (i3 == 3) {
                jSONObject.put("edgeType", "RAISED");
            } else if (i3 == 4) {
                jSONObject.put("edgeType", "DEPRESSED");
            }
            int i4 = this.e;
            if (i4 != 0) {
                jSONObject.put("edgeColor", d(i4));
            }
            int i5 = this.f;
            if (i5 == 0) {
                jSONObject.put("windowType", "NONE");
            } else if (i5 == 1) {
                jSONObject.put("windowType", "NORMAL");
            } else if (i5 == 2) {
                jSONObject.put("windowType", "ROUNDED_CORNERS");
            }
            int i6 = this.h;
            if (i6 != 0) {
                jSONObject.put("windowColor", d(i6));
            }
            if (this.f == 2) {
                jSONObject.put("windowRoundedCornerRadius", this.l);
            }
            String str = this.n;
            if (str != null) {
                jSONObject.put("fontFamily", str);
            }
            switch (this.p) {
                case 0:
                    jSONObject.put("fontGenericFamily", "SANS_SERIF");
                    break;
                case 1:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SANS_SERIF");
                    break;
                case 2:
                    jSONObject.put("fontGenericFamily", "SERIF");
                    break;
                case 3:
                    jSONObject.put("fontGenericFamily", "MONOSPACED_SERIF");
                    break;
                case 4:
                    jSONObject.put("fontGenericFamily", "CASUAL");
                    break;
                case 5:
                    jSONObject.put("fontGenericFamily", "CURSIVE");
                    break;
                case 6:
                    jSONObject.put("fontGenericFamily", "SMALL_CAPITALS");
                    break;
            }
            int i7 = this.r;
            if (i7 == 0) {
                jSONObject.put("fontStyle", "NORMAL");
            } else if (i7 == 1) {
                jSONObject.put("fontStyle", "BOLD");
            } else if (i7 == 2) {
                jSONObject.put("fontStyle", "ITALIC");
            } else if (i7 == 3) {
                jSONObject.put("fontStyle", "BOLD_ITALIC");
            }
            JSONObject jSONObject2 = this.t;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe6)) {
            return false;
        }
        oe6 oe6Var = (oe6) obj;
        JSONObject jSONObject = this.t;
        boolean z = jSONObject == null;
        JSONObject jSONObject2 = oe6Var.t;
        if (z != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || zp2.a(jSONObject, jSONObject2)) && this.a == oe6Var.a && this.b == oe6Var.b && this.c == oe6Var.c && this.d == oe6Var.d && this.e == oe6Var.e && this.f == oe6Var.f && this.h == oe6Var.h && this.l == oe6Var.l && ua0.d(this.n, oe6Var.n) && this.p == oe6Var.p && this.r == oe6Var.r;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.h), Integer.valueOf(this.l), this.n, Integer.valueOf(this.p), Integer.valueOf(this.r), String.valueOf(this.t)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.t;
        this.s = jSONObject == null ? null : jSONObject.toString();
        int r = d09.r(parcel, 20293);
        float f = this.a;
        d09.q(parcel, 2, 4);
        parcel.writeFloat(f);
        int i2 = this.b;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i2);
        int i3 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i3);
        int i4 = this.d;
        d09.q(parcel, 5, 4);
        parcel.writeInt(i4);
        int i5 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i5);
        int i6 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i6);
        int i7 = this.h;
        d09.q(parcel, 8, 4);
        parcel.writeInt(i7);
        int i8 = this.l;
        d09.q(parcel, 9, 4);
        parcel.writeInt(i8);
        d09.l(parcel, 10, this.n);
        int i9 = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeInt(i9);
        int i10 = this.r;
        d09.q(parcel, 12, 4);
        parcel.writeInt(i10);
        d09.l(parcel, 13, this.s);
        d09.s(parcel, r);
    }
}
