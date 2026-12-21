package org.telegram.ui.Opexgram;
import android.os.Build;
import java.util.Locale;

public final class gz2 {
    public static final gz2 b = a(new Locale[0]);
    public final iz2 a;

    public gz2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    public static gz2 a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new gz2(new jz2(sv.e(localeArr))) : new gz2(new hz2(localeArr));
    }

    public static gz2 b(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = fz2.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gz2) {
            return this.a.equals(((gz2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
