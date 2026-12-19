package org.telegram.ui.Opexgram;
import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;

public final class p03 {
    public final String a;
    public final LocusId b;

    public p03(String str) {
        if (TextUtils.isEmpty(str)) {
            bq2.j("id cannot be empty");
            throw null;
        }
        this.a = str;
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = fi.c(str);
        } else {
            this.b = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p03.class != obj.getClass()) {
            return false;
        }
        String str = ((p03) obj).a;
        String str2 = this.a;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final int hashCode() {
        String str = this.a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocusIdCompat[");
        sb.append(this.a.length() + "_chars");
        sb.append("]");
        return sb.toString();
    }
}
