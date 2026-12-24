package org.telegram.ui.Opexgram;
import android.os.Build;
import android.text.TextUtils;

public final class qj3 {
    public tj3 a;

    public qj3(String str, int i, int i2) {
        if (str == null) {
            f67.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            bq2.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new sj3(str, i, i2);
        } else {
            this.a = new tj3(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qj3) {
            return this.a.equals(((qj3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
    public qj3() {
    }

}
