package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

public final class rt2 extends x2 {
    public static final Parcelable.Creator<rt2> CREATOR = new yi7((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final a61 d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rt2() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = ua0.a;
        StringBuilder sb = new StringBuilder(20);
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-');
            sb.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-');
            sb.append(variant);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rt2)) {
            return false;
        }
        rt2 rt2Var = (rt2) obj;
        return this.a == rt2Var.a && ua0.d(this.b, rt2Var.b) && this.c == rt2Var.c && ua0.d(this.d, rt2Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        d09.l(parcel, 3, this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.k(parcel, 5, this.d, i);
        d09.s(parcel, r);
    }

    public rt2(boolean z, String str, boolean z2, a61 a61Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = a61Var;
    }
}
