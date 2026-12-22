package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

public final class d47 extends x2 {
    public static final Parcelable.Creator<d47> CREATOR = new na7((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d47(JSONObject jSONObject) {
        this(jsonUri(jSONObject), jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
    }

    private static Uri jsonUri(JSONObject jsonObject) {
        Uri uri = Uri.EMPTY;
        if (jsonObject.has("url")) {
            try {
                uri = Uri.parse(jsonObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        return uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof d47)) {
            d47 d47Var = (d47) obj;
            if (rx8.a(this.b, d47Var.b) && this.c == d47Var.c && this.d == d47Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder s = xu0.s("Image ", this.c, "x", this.d, " ");
        s.append(uri);
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.k(parcel, 2, this.b, i);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.s(parcel, r);
    }

    public d47(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            bq2.j("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            bq2.j("width and height must not be negative");
            throw null;
        }
    }

    public d47(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
